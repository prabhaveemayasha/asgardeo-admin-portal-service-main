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
import com.asgardeo.admin.portal.backend.common.model.ApiError;
import com.asgardeo.admin.portal.backend.common.utils.ErrorTranslator;
import com.asgardeo.admin.portal.backend.common.utils.APIUtils;
import com.asgardeo.admin.portal.backend.core.constants.RequestConstants;
import com.asgardeo.admin.portal.backend.core.dao.AdminPortalDAO;
import com.asgardeo.admin.portal.backend.core.model.Organization;
import com.asgardeo.admin.portal.backend.core.model.Request;
import com.asgardeo.admin.portal.backend.core.model.grpc.AssociatedTenantModel;
import com.asgardeo.admin.portal.backend.core.model.grpc.UserTenantAssociationsModel;
import com.asgardeo.admin.portal.backend.core.model.response.OwnerDetailsDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.net.ssl.SSLContext;

import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_REQUEST_BODY_IS_NULL;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.INTERNAL_ORG_USER_ASSOC;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.X_AZURE_REF;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Service class for handling owner related operations.
 */
@Service
public class UserService {

    private static final Logger log = LogManager.getLogger(UserService.class);

    @Autowired
    private ScimService scimService;

    @Autowired
    private AdminPortalDAO adminPortalDAO;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${http.tenant.management.endpoint.url}")
    private String tenantManagementEndpointUrl;

    /**
     * Get the owner details of a user.
     *
     * @param username The request body containing the user identifier.
     * @return OwnerDetailsResponse containing the owner details.
     * @throws AdminPortalClientException If a client error occurs while getting the
     *                                    owner details.
     */
    public OwnerDetailsDTO getOwnerDetails(String username)
            throws AdminPortalException {

        if (log.isDebugEnabled()) {
            log.debug("Processing getOwnerDetails request for username: {}", username);
        }

        // Validate request body
        if (username.isBlank()) {
            throw new AdminPortalClientException(ERROR_REQUEST_BODY_IS_NULL.getMessage(),
                    ERROR_REQUEST_BODY_IS_NULL.getCode());
        }

        OwnerDetailsDTO ownerDetailsResponses = new OwnerDetailsDTO();
        List<Organization> associatedOrganizations = new ArrayList<>();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set(X_AZURE_REF, APIUtils.getCorrelationID());

        HttpEntity<String> entity = new HttpEntity<>(headers);
        String url = tenantManagementEndpointUrl + INTERNAL_ORG_USER_ASSOC.replace(":username", username);

        if (log.isDebugEnabled()) {
            log.debug("Making request to tenant management endpoint: {}", url);
        }

        ResponseEntity<UserTenantAssociationsModel> response;
        try {
            response = restTemplate.exchange(url, HttpMethod.GET, entity, UserTenantAssociationsModel.class);
            if (response.getStatusCode() == HttpStatus.OK) {
                UserTenantAssociationsModel userTenantAssociationsModel = response.getBody();
                if (userTenantAssociationsModel != null) {
                    if (log.isDebugEnabled()) {
                        log.debug("Found {} associated tenants for user {}",
                            userTenantAssociationsModel.getAssociatedTenants().size(), username);
                    }
                    

                    for (AssociatedTenantModel organization : userTenantAssociationsModel.getAssociatedTenants()) {
                        associatedOrganizations.add(
                                new Organization(organization.getDomain(), organization.getAssociationType()));
                    }
                    ownerDetailsResponses = new OwnerDetailsDTO(username, associatedOrganizations);
                    return ownerDetailsResponses;
                }
            }
        } catch (HttpClientErrorException e) {
            if (ErrorTranslator.hasMapping(e.getResponseBodyAs(ApiError.class).getCode())) {
                
                if (log.isDebugEnabled()) {
                    log.debug("No tenant associations found for user: {}", username);
                }
               
                return ownerDetailsResponses;
            }
            throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_GET_USER_INFO, e);
        } catch (HttpServerErrorException e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_GET_USER_INFO, e);
        }
        return ownerDetailsResponses;
    }

    public boolean deleteUser(String id) throws AdminPortalException {

        if (log.isDebugEnabled()) {
            log.debug("Processing user deletion request for ID: {}", id);  
        }

        Optional<Request> requestDTO = adminPortalDAO.getRequestById(id);

        if (requestDTO.isEmpty()) {
            log.warn("No request found for ID: {}", id);
            throw new AdminPortalClientException(ErrorMessage.ERROR_REQUEST_BODY_IS_NULL);
        }

        Request request = requestDTO.get();
        if (!request.getRequestStatus().equals(RequestConstants.PENDING)) {
            log.warn("Cannot process non-pending request with ID: {}", id);
            throw new AdminPortalClientException(ErrorMessage.ERROR_REQUEST_ALREADY_RESOLVED);
        }

        String requestIdentifier = request.getRequestIdentifier();
        if (log.isDebugEnabled()) {
            log.debug("Looking up UUID for user: {}", requestIdentifier);
        }
        
        // Get user uuid
        Optional<String> userUUID = scimService.getUserUUID(requestIdentifier);

        if (userUUID.isEmpty()) {
            return false;
        }

        // Delete user
        return scimService.deleteUser(userUUID.get());
    }
}
