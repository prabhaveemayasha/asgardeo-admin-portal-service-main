/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.services;

import com.asgardeo.admin.portal.backend.common.constants.ErrorMessage;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalClientException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalServerException;
import com.asgardeo.admin.portal.backend.common.utils.APIUtils;
import com.asgardeo.admin.portal.backend.core.config.SalesForceConfig;
import com.asgardeo.admin.portal.backend.core.constants.SalesForceConstants;
import com.asgardeo.admin.portal.backend.core.model.SalesForceQueryResponse;
import com.asgardeo.admin.portal.backend.core.model.response.SalesForceDataDTO;
import com.asgardeo.admin.portal.backend.core.model.response.SalesforceApproverDataDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.net.URI;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.X_AZURE_REF;
import static com.asgardeo.admin.portal.backend.core.constants.SOQLConstants.GET_OPPORTUNITY_BY_ID;
import static com.asgardeo.admin.portal.backend.core.constants.SOQLConstants.GET_OPPORTUNITY_NAME_BY_ID;
import static com.asgardeo.admin.portal.backend.core.constants.SOQLConstants.GET_SIMILAR_ORGANIZATIONS_BY_ORGANIZATION_NAME;

@Service
public class SalesForceService {

    private static final Logger log = LogManager.getLogger(SalesForceService.class);

    private final SalesForceConfig salesForceConfig;
    // Token caching properties.
    private String cachedAccessToken;
    private Instant tokenExpiryTime;
    private static final long TOKEN_VALIDITY_PERIOD_SECONDS = 7200; // 2 hours (typical for Salesforce)

    /**
     * Constructor for SalesForceService with required dependencies.
     *
     * @param salesForceConfig Configuration for Salesforce integration
     */
    @Autowired
    public SalesForceService(SalesForceConfig salesForceConfig) {

        this.salesForceConfig = salesForceConfig;
    }

    /**
     * This method is used to get the salesforce data by opportunity name
     *
     * @param tenantName the opportunity name
     * @return the salesforce data
     * @throws AdminPortalClientException if there's a client error while retrieving data
     */
    public List<SalesForceDataDTO> getSalesforceData(String tenantName) throws AdminPortalException {

        if (StringUtils.isBlank(tenantName)) {
            log.debug("Tenant name is blank");
            throw new AdminPortalClientException(ErrorMessage.ERROR_REQUEST_BODY_IS_NULL);
        }

        String query = GET_SIMILAR_ORGANIZATIONS_BY_ORGANIZATION_NAME.replace(SalesForceConstants.ORGANIZATION_NAME,
                tenantName.trim());
        SalesForceQueryResponse response;
        try {
            log.debug("Executing Salesforce query: {}", query);
            response = getSearchQuery(query);
        } catch (AdminPortalException e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_FETCH_SALESFORCE_DATA, e);
        }

        List<SalesForceDataDTO> salesForceData = new ArrayList<>();
        if (response != null && response.getTotalSize() > 0) {
            log.debug("Found {} matching records in Salesforce", response.getTotalSize());
            Object[] records = response.getRecords();
            //map the response to an array of salesforceDataResponse objects
            for (Object record : records) {
                SalesForceDataDTO salesForceDataResponse = new SalesForceDataDTO();
                LinkedHashMap<String, Object> recordMap = (LinkedHashMap<String, Object>) record;

                salesForceDataResponse.setSalesForceId((String) recordMap.get(SalesForceConstants.SALESFORCE_ID));
                salesForceDataResponse.setAccountName(
                        (String) ((LinkedHashMap<String, Object>) recordMap.get(SalesForceConstants.ACCOUNT))
                                .get(SalesForceConstants.ACCOUNT_NAME));
                salesForceDataResponse.setName((String) recordMap.get(SalesForceConstants.OPPORTUNITY_NAME));
                salesForceDataResponse.setSalesRegion(
                        (String) recordMap.get(SalesForceConstants.SALES_REGION));
                salesForceDataResponse.setOwnerName(
                        (String) ((LinkedHashMap<String, Object>) recordMap.get(SalesForceConstants.OWNER))
                                .get(SalesForceConstants.ACCOUNT_MANAGER_NAME));
                salesForceDataResponse.setStatus((String) recordMap.get(SalesForceConstants.STAGE_NAME));
                salesForceData.add(salesForceDataResponse);
            }
        } else {
            log.debug("No matching records found in Salesforce for tenant: {}", tenantName);
        }
        return salesForceData;
    }

    /**
     * This method is used to get the salesforce data by query
     *
     * @param query the query to be executed
     * @return the salesforce data
     * @throws AdminPortalException if there's an error
     */
    public SalesForceQueryResponse getSearchQuery(String query)
            throws AdminPortalException {

        if (StringUtils.isBlank(query)) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_REQUEST_BODY_IS_NULL);
        }

        String accessToken;

        Optional<String> optionalAccessToken = getAccessToken();
        if (optionalAccessToken.isPresent()) {
            accessToken = optionalAccessToken.get();
        } else {
            throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_FETCH_SALESFORCE_ACCESS_TOKEN);
        }

        if (StringUtils.isBlank(accessToken)) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_SALESFORCE_ACCESS_TOKEN_IS_NULL);
        }

        URI uri = UriComponentsBuilder.fromHttpUrl(salesForceConfig.getQueryUrl()).queryParam("q", query.trim()).build()
                .toUri();

        try {
            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(accessToken);
            headers.set(X_AZURE_REF, APIUtils.getCorrelationID());
            HttpEntity<String> entity = new HttpEntity<>(headers);

            ResponseEntity<String> responseEntity = restTemplate.exchange(uri, HttpMethod.GET, entity, String.class);

            if (responseEntity.getStatusCode() == HttpStatus.OK) {
                return new ObjectMapper().readValue(responseEntity.getBody(), SalesForceQueryResponse.class);
            } else {
                throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_FETCH_REQUEST_DATA);
            }
        } catch (IOException e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_FETCH_REQUEST_DATA, e);
        }
    }

    /**
     * This method is used to get the salesforce data by id
     *
     * @param id the id of the salesforce data
     * @return the salesforce data
     * @throws AdminPortalClientException if there's a client error
     * @throws AdminPortalServerException if there's a server error
     */
    public SalesforceApproverDataDTO getSalesforceDataById(String id) throws AdminPortalException {

        if (StringUtils.isBlank(id)) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_REQUEST_BODY_IS_NULL);
        }

        SalesforceApproverDataDTO response = new SalesforceApproverDataDTO();
        String query = GET_OPPORTUNITY_BY_ID.replace(SalesForceConstants.OPPORTUNITY_ID, id);
        SalesForceQueryResponse salesForceQueryResponseModel;

        salesForceQueryResponseModel = getSearchQuery(query);

        if (salesForceQueryResponseModel.getTotalSize() == 1) {
            LinkedHashMap<String, Object> record =
                    (LinkedHashMap<String, Object>) salesForceQueryResponseModel.getRecords()[0];
            LinkedHashMap<String, Object> account =
                    (LinkedHashMap<String, Object>) record.get(SalesForceConstants.ACCOUNT);
            LinkedHashMap<String, Object> owner = (LinkedHashMap<String, Object>) record.get(SalesForceConstants.OWNER);

            response.setCompanyName((String) account.get(SalesForceConstants.ACCOUNT_NAME));
            response.setSalesRegion((String) record.get(SalesForceConstants.SALES_REGION));
            response.setSalesSubRegion((String) record.get(SalesForceConstants.SALES_SUB_REGION));
            response.setCountry((String) account.get(SalesForceConstants.BILLING_COUNTRY));
            response.setTechnicalOwner((String) record.get(SalesForceConstants.TECHNICAL_OWNER));
            response.setAccountManager((String) owner.get(SalesForceConstants.ACCOUNT_MANAGER_NAME));
            response.setArrValue(record.get(SalesForceConstants.ARR_VALUE).toString());
        }
        return response;
    }

    public Optional<String> getOpportunityNameById(String id) throws AdminPortalException {

        if (StringUtils.isBlank(id)) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_REQUEST_BODY_IS_NULL);
        }

        String query = GET_OPPORTUNITY_NAME_BY_ID.replace(SalesForceConstants.OPPORTUNITY_ID, id);
        SalesForceQueryResponse salesForceQueryResponseModel;

        salesForceQueryResponseModel = getSearchQuery(query);

        // Check if the response contains records and if the total size is 1. there can be only one record since the id is unique
        if (salesForceQueryResponseModel.getTotalSize() == 1) {
            LinkedHashMap<String, Object> record =
                    (LinkedHashMap<String, Object>) salesForceQueryResponseModel.getRecords()[0];
            return Optional.of((String) record.get(SalesForceConstants.OPPORTUNITY_NAME));
        }
        return Optional.empty();
    }

    /**
     * This method is used to get the access token from salesforce
     * The token is cached for a limited period to avoid requesting a new token on every API call.
     *
     * @return the access token
     * @throws AdminPortalServerException if there's a server error getting the access token
     */
    private Optional<String> getAccessToken() throws AdminPortalServerException {

        // Check if we have a valid cached token.
        if (cachedAccessToken != null && tokenExpiryTime != null && Instant.now().isBefore(tokenExpiryTime)) {
            log.debug("Using cached Salesforce access token");
            return Optional.of(cachedAccessToken);
        }

        String clientId = salesForceConfig.getClientId();
        String clientSecret = salesForceConfig.getClientSecret();

        // Build request body.
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(salesForceConfig.getTokenUrl())
                .queryParam("grant_type", salesForceConfig.getGrantType())
                .queryParam("client_id", clientId)
                .queryParam("client_secret", clientSecret);

        // Create headers.
        HttpHeaders headers = new HttpHeaders();
        headers.set(X_AZURE_REF, APIUtils.getCorrelationID());
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            // Make POST request.
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> response =
                    restTemplate.exchange(builder.toUriString(), HttpMethod.POST, entity, String.class);

            // Extract the access token.
            if (response.getStatusCode() == HttpStatus.OK) {
                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode jsonNode = objectMapper.readTree(Objects.requireNonNull(response.getBody()));

                // Cache the token.
                cachedAccessToken = jsonNode.get(SalesForceConstants.ACCESS_TOKEN_KEY).asText();
                log.debug("Successfully obtained new Salesforce access token");

                // Set expiry time (with a small buffer to ensure we refresh before actual expiry).
                long expiresIn = jsonNode.has("expires_in") ?
                        jsonNode.get("expires_in").asLong() : this.TOKEN_VALIDITY_PERIOD_SECONDS;
                tokenExpiryTime =
                        Instant.now().plusSeconds((long) (expiresIn * 0.9)); // 10% buffer before actual expiry
                return Optional.of(cachedAccessToken);
            }
        } catch (JsonProcessingException e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_JSON_PARSING_ERROR, e);
        }
        return Optional.empty();
    }
}
