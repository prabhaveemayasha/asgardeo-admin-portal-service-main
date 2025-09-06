/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.services;

import com.asgardeo.admin.portal.backend.common.exception.AdminPortalClientException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalServerException;
import com.asgardeo.admin.portal.backend.common.secret.Secrets;
import com.asgardeo.admin.portal.backend.common.utils.APIUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Optional;

import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_CODE_NO_USER_FOUND;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_FAILED_TO_DELETE_USER;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_JSON_PARSING_ERROR;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_SCIM_CALL_FAILED;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.X_AZURE_REF;

/**
 * Service class for SCIM operations.
 */
@Service
public class ScimService {

    private static final Logger log = LogManager.getLogger(ScimService.class);

    @Value("${scim.url}")
    private String scimUrl;

    @Autowired
    private Secrets secrets;

    @Autowired
    private RestTemplate restTemplate;

    /**
     * Gets the UUID of a user by their username.
     *
     * @param username The username to look up.
     * @return The UUID of the user.
     * @throws AdminPortalException If the user cannot be found.
     */
    public Optional<String> getUserUUID(String username) throws AdminPortalException {

        if(log.isDebugEnabled()) {
            log.debug("Looking up UUID for username: {}", username);
        }

        String url = scimUrl + "/Users?filter=userName eq " + username;

        if (log.isDebugEnabled()) {
            log.debug("SCIM request URL: {}", url);
            
        }

        // Create headers.
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(secrets.getUserDeletionUserUsername(), secrets.getUserDeletionUserPassword());
        headers.set(X_AZURE_REF, APIUtils.getCorrelationID());

        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                ObjectMapper objectMapper = new ObjectMapper();
                JsonNode jsonNode = objectMapper.readTree(response.getBody());

                if (jsonNode.has("Resources") && jsonNode.get("Resources").isArray() &&
                        jsonNode.get("Resources").size() > 0) {
                    String uuid = jsonNode.get("Resources").get(0).get("id").asText();
                    return Optional.of(uuid);
                }
            }
        } catch (HttpClientErrorException e) {
            throw new AdminPortalClientException(ERROR_CODE_NO_USER_FOUND, e);
        } catch (HttpServerErrorException e) {
            throw new AdminPortalServerException(ERROR_SCIM_CALL_FAILED, e);
        } catch (JsonProcessingException e) {
            throw new AdminPortalServerException(ERROR_JSON_PARSING_ERROR, e);
        }
        return Optional.empty();
    }

    /**
     * Deletes a user from SCIM.
     *
     * @param userUUID The UUID of the user to be deleted.
     * @return true if the user was successfully deleted, false otherwise.
     * @throws AdminPortalException
     */
    public boolean deleteUser(String userUUID) throws AdminPortalException {

        String url = scimUrl + "/Users/" + userUUID;

        if (log.isDebugEnabled()) {
            log.debug("SCIM delete request URL: {}", url);
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(secrets.getUserDeletionUserUsername(), secrets.getUserDeletionUserPassword());
        headers.set(X_AZURE_REF, APIUtils.getCorrelationID());
        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.DELETE, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                return true;
            }

        } catch (HttpClientErrorException e) {
            throw new AdminPortalClientException(ERROR_FAILED_TO_DELETE_USER, e);
        } catch (HttpServerErrorException e) {
            throw new AdminPortalServerException(ERROR_SCIM_CALL_FAILED, e);
        }
        return false;
    }
}
