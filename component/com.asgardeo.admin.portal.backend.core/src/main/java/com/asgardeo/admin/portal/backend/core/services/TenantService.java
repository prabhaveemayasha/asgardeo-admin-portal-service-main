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
import com.asgardeo.admin.portal.backend.common.secret.Secrets;
import com.asgardeo.admin.portal.backend.common.utils.APIUtils;
import com.asgardeo.admin.portal.backend.core.constants.ApiConstants;
import com.asgardeo.admin.portal.backend.core.constants.SubscriptionConstants;
import com.asgardeo.admin.portal.backend.core.dao.AdminPortalDAO;
import com.asgardeo.admin.portal.backend.core.model.Request;
import com.asgardeo.admin.portal.backend.core.model.SubscriptionDetails;
import com.asgardeo.admin.portal.backend.core.model.TenantDetailsModel;
import com.asgardeo.admin.portal.backend.core.model.grpc.AssociatedTenantModel;
import com.asgardeo.admin.portal.backend.core.model.grpc.TierDetails;
import com.asgardeo.admin.portal.backend.core.model.grpc.UserTenantAssociationsModel;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationDetailsDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationTierDetailsDTO;
import com.asgardeo.admin.portal.backend.core.model.response.TierDetailsResponseDTO;
import com.asgardeo.admin.portal.backend.core.services.subscription.SubscriptionService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.GetSubscriptionResponse;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.GetTiersResponse;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.Subscription;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.SubscriptionMetadata;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.MalformedURLException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_REQUEST_BODY_IS_NULL;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.ASSOCIATED_TENANTS;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.GET_DOMAIN;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.INTERNAL_ORG_USER_ASSOC;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.MEMBER;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.ORGANIZATION_NAME_ATTRIBUTE_KEY;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.USERNAME_ATTRIBUTE_KEY;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.X_AZURE_REF;

/**
 * Service class for Organization management operations.
 */
@Service
public class TenantService {

    private static final Logger log = LogManager.getLogger(TenantService.class);

    @Value("${http.tenant.management.endpoint.url}")
    private String tenantManagementEndpointUrl;

    @Value("${tenant.deletion.token.url}")
    private String tenantDeletionTokenUrl;

    @Value("${tenant.deletion.username}")
    private String tenantDeletionAppId;

    @Value("${tenant.deletion.scopes}")
    private String tenantDeletionScope;

    @Value("${user.api.url}")
    private String userApiUrl;

    @Value("${tenant.lifecycle.api.url}")
    private String tenantLifecycleApiUrl;

    @Value("${tenant.metadata.api.url}")
    private String tenantMetadataApiUrl;

    @Value("${tenant.deletion.api.url}")
    private String tenantDeletionApiUrl;

    @Value("${tenant.reservation.api.url}")
    private String tenantReservationApiUrl;

    @Autowired
    private AdminPortalDAO adminPortalDAO;

    @Autowired
    private SubscriptionService subscriptionService;

    @Autowired
    private ScimService scimService;

    @Autowired
    private Secrets secrets;

    @Value("${admin-portal.tenant.domain}")
    private String ADMIN_PORTAL_TENANT_DOMAIN;

    @Autowired
    private RestTemplate restTemplate;

    /**
     * This method is used to get the organization details of the user.
     */
    public List<OrganizationDetailsDTO> getOrganizationDetails(String value)
            throws AdminPortalException {
        log.debug("Getting organization details for value: {}", value);

        if (StringUtils.isBlank(value)) {
            throw new AdminPortalClientException(ERROR_REQUEST_BODY_IS_NULL);
        }
        /**
         * Determine the identifier and subIdentifier based on the input value.
         * The value variable may have the following formats:
         * 1. organizationName eq wso2 -> Searching by organization name.
         * 2. organizationName eq tom@wso2.com -> Searching by username.
         * 3. username eq tom@wso2.com -> Searching by username.
         * 4. username eq wso2 -> Searching by organization name.
         * 5. tom@wso2.com -> Called from another internal service.
         */
        String identifier;
        String subIdentifier;

        // Handle case 5: Direct value without any identifier.
        if (value.split(" ").length < 3) {
            subIdentifier = value;
            log.debug("Processing direct value: {}", subIdentifier);
        } else {
            // Handle cases 1 to 4: Extract identifier and subIdentifier.
            identifier = value.split(" ")[0];
            subIdentifier = value.split(" ")[2];
            log.debug("Processing value with identifier: {} and subIdentifier: {}", identifier, subIdentifier);
        }

        // Determine the identifier type based on the subIdentifier format.
        // Handles cases 2 and 4: Check if subIdentifier contains '@' to identify it as a username.
        if (subIdentifier.contains("@")) {
            identifier = USERNAME_ATTRIBUTE_KEY;
        } else {
            identifier = ORGANIZATION_NAME_ATTRIBUTE_KEY;
        }
        log.debug("Determined identifier type: {}", identifier);

        // Return the organization data based on the identifier type.
        List<OrganizationDetailsDTO> results = switch (identifier) {
            case ORGANIZATION_NAME_ATTRIBUTE_KEY -> getOrganizationDataByDomainName(subIdentifier);
            case USERNAME_ATTRIBUTE_KEY -> getOrganizationDataByUsername(subIdentifier);
            default -> null;
        };

        return results;
    }

    /**
     * This method is used to get the organization details of the user by domain
     * name.
     */
    private List<OrganizationDetailsDTO> getOrganizationDataByDomainName(String domainName)
            throws AdminPortalException {

        List<OrganizationDetailsDTO> tenants = new ArrayList<>();

        Optional<TenantDetailsModel> tenantResponseModel = getTenantDetailsByTenantDomain(domainName);

        if (tenantResponseModel.isPresent()) {
            tenants.add(
                    new OrganizationDetailsDTO(tenantResponseModel.get().getId(),
                            tenantResponseModel.get().getOwner(),
                            tenantResponseModel.get().getDomain(), MEMBER));
        }

        // Check if the tenant is already requested for deletion.
        tenants = validateDeletionRequests(tenants);

        return tenants;
    }

    /**
     * This method is used to get the organization tier as a list.
     * if the request organizationRequestBody has a username it will return all the details of organizations owned by the user.
     */
    public List<TierDetailsResponseDTO> getOrganizationTierDataList(
            String organizationName)
            throws AdminPortalException {

        List<OrganizationDetailsDTO> organizationDetails = getOrganizationDetails(organizationName);

        List<TierDetailsResponseDTO> tierDetails = new ArrayList<>();

        for (OrganizationDetailsDTO organization : organizationDetails) {
            try {
                TierDetails tierDetail =
                        subscriptionService.getSubscriptionTierInfo(organization.getOrganizationName());
                SubscriptionDetails subscriptionDetails =
                        subscriptionService.getSubscriptionTierMetaDataInfo(organization.getOrganizationName());
                String usecase = subscriptionDetails.getUsecase();
                if (tierDetail != null) {
                    tierDetails.add(new TierDetailsResponseDTO(tierDetail.getUuid(),
                            tierDetail.getName(), organization.getOwnerName(), organization.getOrganizationName(),
                            organization.getAssociationType(), usecase));
                }

            } catch (AdminPortalServerException e) {
                // If the tenant is not found, continue to the next tenant
                if (Objects.equals(e.getErrorCode(), ErrorMessage.ERROR_GETTING_SUBSCRIPTION.getCode())) {
                    continue;
                }

                throw new AdminPortalServerException(ErrorMessage.ERROR_GETTING_SUBSCRIPTION, e);
            }
        }
        return tierDetails;
    }

    /**
     * This method is used to get the organization tier details.
     */
    public OrganizationTierDetailsDTO getOrganizationTierDetails(
            String organizationName)
            throws AdminPortalException {

        Optional<TenantDetailsModel> tenantDetails =
                getTenantDetailsByTenantDomain(organizationName);

        TierDetails tierDetail =
                subscriptionService.getSubscriptionTierInfo(organizationName);

        SubscriptionDetails subscriptionDetails = subscriptionService
                .getSubscriptionTierMetaDataInfo(tenantDetails.get().getDomain());

        List<String> existingTierRequests = getExistingTierRequests(tenantDetails.get().getDomain());

        OrganizationTierDetailsDTO organizationTierDetailsDTO = new OrganizationTierDetailsDTO(
                tierDetail.getUuid(),
                tierDetail.getName(),
                tenantDetails.get().getOwner(),
                tenantDetails.get().getDomain(),
                MEMBER,
                existingTierRequests,
                subscriptionDetails);

        return organizationTierDetailsDTO;
    }

    /**
     * This method is used to get the tenant details by tenant domain.
     *
     * @param tenantDomain
     * @return
     * @throws MalformedURLException
     * @throws AdminPortalServerException
     */
    public Optional<TenantDetailsModel> getTenantDetailsByTenantDomain(String tenantDomain)
            throws AdminPortalException {
        log.debug("Getting tenant details for domain: {}", tenantDomain);

        try {
            // Use the autowired RestTemplate bean configured with mTLS
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Set correlation id.
            headers.set(X_AZURE_REF, APIUtils.getCorrelationID());

            HttpEntity<String> entity = new HttpEntity<>(headers);

            String url = URI.create(tenantManagementEndpointUrl + GET_DOMAIN.replace(":tenant-domain", tenantDomain))
                    .toURL().toString();
            log.debug("Making request to: {}", url);

            ResponseEntity<TenantDetailsModel> response;
            // Use the autowired RestTemplate bean
            response = this.restTemplate.exchange(url, HttpMethod.GET, entity, TenantDetailsModel.class);
            if (response.getStatusCode().equals(HttpStatus.OK)) {
                TenantDetailsModel details = response.getBody();
                return Optional.ofNullable(details);
            }
        } catch (HttpClientErrorException e) {
            String responseBody = e.getResponseBodyAsString();
            if (responseBody.contains(ErrorMessage.ERROR_NON_EXISTING_TENANT_DOMAIN.getCode())) {
                throw new AdminPortalClientException(ErrorMessage.ERROR_NON_EXISTING_TENANT_DOMAIN, e);
            }
        } catch (MalformedURLException e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_CODE_ERROR_GETTING_TENANT_INFO, e);
        }
        return Optional.empty();
    }

    /**
     * This method is used to get the associated tenant details of the user by
     * username.
     *
     * @param username
     * @return
     * @throws AdminPortalException
     */
    public Optional<UserTenantAssociationsModel> getAssociatedTenantDetailsByUsername(String username)
            throws AdminPortalException {

        if (username.isBlank()) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_CODE_NO_USER_FOUND);
        }

        // Use the autowired RestTemplate bean configured with mTLS
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set(X_AZURE_REF, APIUtils.getCorrelationID());

        HttpEntity<String> entity = new HttpEntity<>(headers);
        String url = tenantManagementEndpointUrl + INTERNAL_ORG_USER_ASSOC.replace(":username", username);
        ResponseEntity<UserTenantAssociationsModel> response;
        try {
            // Use the autowired RestTemplate bean
            response = this.restTemplate.exchange(url, HttpMethod.GET, entity, UserTenantAssociationsModel.class);
            if (response.getStatusCode().equals(HttpStatus.OK)) {
                return Optional.ofNullable(response.getBody());
            }
        } catch (HttpClientErrorException e) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_NO_ASSOCIATION_FOUND_FOR_USER, username, e);
        } catch (HttpServerErrorException e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_CODE_ERROR_GETTING_TENANT_INFO, e);
        }
        return Optional.empty();
    }

    /**
     * This method is used to get the organization details of the user by username.
     *
     * @param username
     * @return
     * @throws AdminPortalClientException
     */
    private List<OrganizationDetailsDTO> getOrganizationDataByUsername(String username)
            throws AdminPortalException {

        List<OrganizationDetailsDTO> tenants = new ArrayList<>();

        Optional<UserTenantAssociationsModel> tenantResponseModel = getAssociatedTenantDetailsByUsername(username);

        if (tenantResponseModel.isPresent()) {
            for (AssociatedTenantModel tenant : tenantResponseModel.get().getAssociatedTenants()) {
                tenants.add(new OrganizationDetailsDTO(tenant.getId(), username, tenant.getDomain(),
                        tenant.getAssociationType()));
            }
            // Check if the tenant is already requested for deletion.
            List<OrganizationDetailsDTO> filterTenants = validateDeletionRequests(tenants);
            tenants = filterTenants;
        }

        return tenants;
    }

    /**
     * This method is used to validate the deletion requests.
     *
     * @param tenants
     * @return
     */
    private List<OrganizationDetailsDTO> validateDeletionRequests(List<OrganizationDetailsDTO> tenants) {

        List<OrganizationDetailsDTO> filterTenants = new ArrayList<>(tenants);

        // Remove if the tenant requested for deletion is the super tenant.
        filterTenants.removeIf(tenant -> tenant.getOrganizationName().equals(ADMIN_PORTAL_TENANT_DOMAIN));

        // Check for existing tenantDeletionRequests.
        filterTenants = checkTenantExistence(filterTenants);

        // Return if the tenant association is not MEMBER.
        filterTenants.removeIf(tenant -> !tenant.getAssociationType().equals(MEMBER));

        return filterTenants;
    }

    /**
     * This method is used to check if the tenant is already requested for deletion.
     *
     * @param tenantsList
     * @return
     */
    private List<OrganizationDetailsDTO> checkTenantExistence(List<OrganizationDetailsDTO> tenantsList) {

        tenantsList.forEach(tenant -> {
            List<Request> existingTenants =
                    adminPortalDAO.getOrganizationDeletionRequestsByName(tenant.getOrganizationName());
            if (!existingTenants.isEmpty()) {// Get tenant name from request
                // Get all existing tenant deletion requestIds in a List of Strings
                List<String> existingTenantDeletionRequestIds = new ArrayList<>();
                existingTenants.forEach(existingTenant -> existingTenantDeletionRequestIds.add(
                        existingTenant.getRequestId().toString()));
                tenant.setExistingRequests(existingTenantDeletionRequestIds);
            }
        });
        return tenantsList;
    }

    /**
     * This method is used to get the existing tier requests. for the organization
     *
     * @param tenantName
     * @return
     */
    public List<String> getExistingTierRequests(String tenantName) {

        List<Request> existingTierRequests = adminPortalDAO.getExistingTierRequestsByName(tenantName);
        List<String> existingRequestIds = new ArrayList<>();
        if (existingTierRequests != null && !existingTierRequests.isEmpty()) {
            existingTierRequests.stream().forEach(request -> {
                existingRequestIds.add(request.getRequestId().toString());
            });
        }
        return existingRequestIds;
    }

    /**
     * This method is used to delete the organization.
     *
     * @param id The request ID.
     * @return true if the organization is deleted successfully, false otherwise.
     * @throws AdminPortalException If an error occurs while deleting the organization.
     */
    public boolean deleteOrganization(String id) throws AdminPortalException {

        Optional<Request> requestData = adminPortalDAO.getRequestById(id);
        if (requestData.isEmpty()) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_FETCH_REQUEST_DATA);
        }

        // Get tenant domain and tenant owner's username.
        String tenantDomain = requestData.get().getRequestIdentifier();
        log.debug("Found tenant domain: {} for request ID: {}", tenantDomain, id);

        // Get access token.
        String accessToken = getTenantDeletionAccessToken();
        log.debug("Successfully obtained tenant deletion access token");

        // Get tenant UUID.
        String tenantUUID = this.getTenantDetailsByTenantDomain(tenantDomain).get().getId();

        // Owner UUID.
        Optional<String> ownerUUID =
                scimService.getUserUUID(this.getTenantDetailsByTenantDomain(tenantDomain).get().getOwner());

        // Confirm tenant domain where the tenant belongs to the users.
        if (ownerUUID.isEmpty() || !isOrganizationOwner(tenantDomain, ownerUUID.get())) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_ORGANIZATION_DOESNT_BELONG_TO_USER);
        }

        // Deactivate the tenant.
        if (!deactivateTenant(tenantUUID)) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_DEACTIVATE_ORGANIZATION);
        }

        // Delete the tenant.
        if (!deleteTenant(tenantUUID, accessToken)) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_DELETE_ORGAIZATION);
        }

        if (!deleteTenantMetadata(tenantUUID)) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_DELETE_ORGAIZATION_METADATA);
        }

        // Delete from centralOrgRegistrationRepository.
        if (!deleteCentralOrgRegistrationRepository(tenantDomain, accessToken)) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_DELETE_FROM_CENTRAL_ORG);
        }

        return true;
    }

    /**
     * Get the tenant deletion access token.
     *
     * @return The access token.
     */
    private String getTenantDeletionAccessToken() throws AdminPortalException {
        log.debug("Requesting tenant deletion access token");

        // Build request body.
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(tenantDeletionTokenUrl);

        // Create headers.
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        headers.setBasicAuth(tenantDeletionAppId, secrets.getTenantDeletionAppSecret());
        headers.set(X_AZURE_REF, APIUtils.getCorrelationID());

        // Create request body for tenant deletion access token.
        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type", "password");
        body.add("username", secrets.getTenantDeletionUserUsername());
        body.add("password", secrets.getTenantDeletionUserPassword());
        body.add("scope", tenantDeletionScope);

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(body, headers);

        try {
            // Make POST request.
            ResponseEntity<String> response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.POST,
                    entity,
                    String.class);

            if (response.getStatusCode().isError()) {
                throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_GET_ACCESS_TOKEN);
            }

            // Extract the access token
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode json = objectMapper.readTree(response.getBody());
            String token = json.get("access_token").asText();
            return token;

        } catch (JsonProcessingException e) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_GET_ACCESS_TOKEN, e);
        }
    }

    /**
     * Check if the tenant is owned by the user
     *
     * @param tenantDomain The tenant domain
     * @param userId       The user ID
     * @return true if the tenant is owned by the user, false otherwise
     */
    private boolean isOrganizationOwner(String tenantDomain, String userId) throws AdminPortalClientException {


        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(secrets.getTenantDeletionUserUsername(), secrets.getTenantDeletionUserPassword());
        headers.set(X_AZURE_REF, APIUtils.getCorrelationID());

        HttpEntity<String> entity = new HttpEntity<>(headers);

        String url = String.format(userApiUrl + "%s", userId);

        try {
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode jsonNode = objectMapper.readTree(response.getBody());
                JsonNode associatedTenantsNode = jsonNode.get(ASSOCIATED_TENANTS);

                if (associatedTenantsNode != null && associatedTenantsNode.isArray()) {
                    for (JsonNode tenantNode : associatedTenantsNode) {
                        Map<String, Object> tenantDetails = objectMapper.convertValue(tenantNode, Map.class);
                        if (tenantDetails.get(ApiConstants.DOMAIN).equals(tenantDomain)) {
                            return true;
                        }
                    }
                }
            } else {
                throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_GET_USER_INFO);
            }
        } catch (JsonProcessingException e) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_JSON_PARSING_ERROR);
        }
        return false;
    }

    /**
     * Deactivate the tenant
     *
     * @param tenantUUID The tenant UUID
     * @return true if the tenant is deactivated successfully, false otherwise
     */
    private boolean deactivateTenant(String tenantUUID) throws AdminPortalServerException {


        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBasicAuth(secrets.getTenantDeletionUserUsername(), secrets.getTenantDeletionUserPassword());

        // Generate correlation ID for tracking
        headers.set(X_AZURE_REF, APIUtils.getCorrelationID());
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> bodyMap = Map.of(
                "activated", "FALSE");
        String body;
        try {
            body = objectMapper.writeValueAsString(bodyMap);
        } catch (JsonProcessingException e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_JSON_PARSING_ERROR, e);
        }

        HttpEntity<String> entity = new HttpEntity<>(body, headers);

        String url = String.format(tenantLifecycleApiUrl, tenantUUID);

        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.PUT, entity, String.class);

        if (response.getStatusCode().is2xxSuccessful()) {
            return true;
        } else {
            throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_DEACTIVATE_ORGANIZATION);
        }
    }

    /**
     * Delete the tenant
     *
     * @param tenantUUID The tenant UUID
     * @return true if the tenant is deleted successfully, false otherwise
     */
    private boolean deleteTenant(String tenantUUID, String accessToken) throws AdminPortalException {

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);

        // Generate correlation ID for tracking.
        String correlationId = UUID.randomUUID().toString();

        // Set the 'x-azure-ref' header.
        headers.set(X_AZURE_REF, correlationId);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        String url = String.format(tenantDeletionApiUrl, tenantUUID);

        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.DELETE, entity, String.class);

        if (response.getStatusCode().is2xxSuccessful()) {
            return true;
        } else if (response.getStatusCode().isError()) {
            throw new AdminPortalException(ErrorMessage.ERROR_FAILED_TO_DELETE_ORGAIZATION);
        }
        return false;
    }

    /**
     * Delete the tenant metadata
     *
     * @param tenantUUID The tenant UUID
     * @return true if the tenant metadata is deleted successfully, false otherwise
     */
    private boolean deleteTenantMetadata(String tenantUUID) throws AdminPortalClientException {

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.valueOf(MediaType.ALL_VALUE)));
        headers.setBasicAuth(secrets.getTenantDeletionUserUsername(), secrets.getTenantDeletionUserPassword());

        // Generate Correletion id
        String correlationId = UUID.randomUUID().toString();

        headers.set(X_AZURE_REF, correlationId);
        HttpEntity<String> entity = new HttpEntity<>(headers);

        String url = String.format(tenantMetadataApiUrl, tenantUUID);

        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.DELETE, entity, String.class);

        if (response.getStatusCode().is2xxSuccessful()) {
            return true;
        } else {
            throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_DELETE_ORGAIZATION_METADATA);
        }
    }

    /**
     * Delete the tenant from centralOrgRegistrationRepository
     *
     * @param tenantDomain The tenant domain
     * @param accessToken  The access token
     * @return true if the tenant is deleted successfully, false otherwise
     */
    private boolean deleteCentralOrgRegistrationRepository(String tenantDomain, String accessToken)
            throws AdminPortalException {

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.valueOf(MediaType.ALL_VALUE)));
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(accessToken);

        // Generate correlation ID for tracking.
        String correlationId = UUID.randomUUID().toString();

        // set this header 'x-azure-ref'
        headers.set(X_AZURE_REF, correlationId);
        HttpEntity<String> entity = new HttpEntity<>(headers);

        String url = String.format(tenantReservationApiUrl, tenantDomain);

        ResponseEntity<String> response = restTemplate.exchange(url,
                HttpMethod.DELETE, entity, String.class);

        if (response.getStatusCode().is2xxSuccessful()) {
            return true;
        } else {
            throw new AdminPortalException(ErrorMessage.ERROR_FAILED_TO_DELETE_FROM_CENTRAL_ORG);
        }
    }

    /**
     * Updates the organization tier
     * @param id
     * @return
     * @throws AdminPortalException
     */
    public boolean updateOrganizationTier(String id) throws AdminPortalException {

        Optional<Request> requestDetails = adminPortalDAO.getRequestById(id);
        if (requestDetails.isEmpty()) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_FETCH_REQUEST_DATA);
        }

        try {
            Request requestData = requestDetails.get();
            // Get the request properties
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(requestData.getRequestProperties());
            JsonNode requestedSubscriptionDetails = jsonNode.get(SubscriptionConstants.SUBSCRIPTION_DETAILS);

            List<SubscriptionMetadata> subscriptionDetails = new ArrayList<>();
            if (!requestedSubscriptionDetails.isNull() && requestedSubscriptionDetails.isObject()) {
                requestedSubscriptionDetails.fields().forEachRemaining(entry -> {
                    String key = entry.getKey();
                    JsonNode valueNode = entry.getValue();

                    // Ensure valueNode is not null before calling asText()
                    String value = (!valueNode.isNull()) ? checkUnlimited(valueNode.asText()) : "";
                    key = SubscriptionConstants.ATTRIBUTE_MAP.getOrDefault(key, key);

                    subscriptionDetails.add(
                            SubscriptionMetadata.newBuilder()
                                    .setAttributeName(key)
                                    .setAttributeValue(value)
                                    .build());
                });
            }

            String orgHandle = requestData.getRequestIdentifier();

            // Get current subscription details for organization.
            GetSubscriptionResponse currentSubscriptionDetails = subscriptionService
                    .getSubscriptionByOrgHandle(orgHandle);
            // Extract required variables from the response.
            Subscription currentSubscriptionData = currentSubscriptionDetails.getSubscription();

            // Extract required variables from the response.
            String orgUUID = currentSubscriptionData.getOrgId();
            String currentSubscriptionUUID = currentSubscriptionData.getUuid();
            String billingAccountEmail = currentSubscriptionData.getBillingAccountEmail();
            long billingTimestamp = currentSubscriptionData.getBillingDate();

            // Get the UUID of the Tier needs to subscribe.
            // This part can be eliminated if we can get the UUID as an input.
            GetTiersResponse getTiers = subscriptionService.getTiers();

            String newTierUUID = getTiers.getTierListList().stream()
                    .filter(tier -> tier.getName().equals(jsonNode.get(SubscriptionConstants.TIER).asText()))
                    .findFirst()
                    .map(tier -> tier.getUuid())
                    .orElse(null);

            // If cannot find any matching tier for the given tier name.
            if (StringUtils.isBlank(newTierUUID)) {
                throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_GET_TIER_INFO);
            }

            // Update Old Subscription status
            subscriptionService.updateSubscription(orgUUID, orgHandle, newTierUUID, currentSubscriptionUUID,
                    billingTimestamp, billingAccountEmail, subscriptionDetails);

            return true;

        } catch (JsonProcessingException e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_JSON_PARSING_ERROR, e);
        }
    }

    /**
     * Check if the value is "unlimited" and return "-1" if it is, otherwise return
     * the original value.
     *
     * @param value The value to check.
     * @return "-1" if the value is "unlimited", otherwise the original value.
     */
    private String checkUnlimited(String value) {

        if (value.equalsIgnoreCase("unlimited")) {
            return "-1";
        } else {
            return value;
        }
    }
}
