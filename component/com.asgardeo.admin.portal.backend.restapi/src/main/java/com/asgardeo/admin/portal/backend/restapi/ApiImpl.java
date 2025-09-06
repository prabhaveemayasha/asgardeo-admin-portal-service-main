/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.restapi;

import com.asgardeo.admin.portal.backend.common.config.ScopesConfig;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalClientException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalServerException;
import com.asgardeo.admin.portal.backend.core.model.Organization;
import com.asgardeo.admin.portal.backend.core.model.TiersList;
import com.asgardeo.admin.portal.backend.core.model.requests.RequestApprovalDTO;
import com.asgardeo.admin.portal.backend.core.model.requests.RequestCreationDTO;
import com.asgardeo.admin.portal.backend.core.model.requests.RequestSearchDTO;
import com.asgardeo.admin.portal.backend.core.model.requests.RequestUserDTO;
import com.asgardeo.admin.portal.backend.core.model.requests.identifierDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationDeletionRequestDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationDetailsDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationTierDetailsDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OwnerDeletionRequestDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OwnerDetailsDTO;
import com.asgardeo.admin.portal.backend.core.model.response.RequestsListDTO;
import com.asgardeo.admin.portal.backend.core.model.response.SalesForceDataDTO;
import com.asgardeo.admin.portal.backend.core.model.response.SalesforceApproverDataDTO;
import com.asgardeo.admin.portal.backend.core.model.response.TierDetailsResponseDTO;
import com.asgardeo.admin.portal.backend.core.model.response.TierUpdateRequestDTO;
import com.asgardeo.admin.portal.backend.core.services.RequestService;
import com.asgardeo.admin.portal.backend.core.services.SalesForceService;
import com.asgardeo.admin.portal.backend.core.services.TenantService;
import com.asgardeo.admin.portal.backend.core.services.TierService;
import com.asgardeo.admin.portal.backend.core.services.UserService;
import com.asgardeo.admin.portal.backend.restapi.delegates.OrganizationControllerDelegate;
import com.asgardeo.admin.portal.backend.restapi.delegates.RequestControllerDelegate;
import com.asgardeo.admin.portal.backend.restapi.delegates.SalesforceControllerDelegate;
import com.asgardeo.admin.portal.backend.restapi.delegates.TierControllerDelegate;
import com.asgardeo.admin.portal.backend.restapi.delegates.UserControllerDellegate;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

import javax.validation.constraints.NotNull;

import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_JSON_PARSING_ERROR;
import static com.asgardeo.admin.portal.backend.common.constants.RequestTypes.ORGANIZATION_DELETION;
import static com.asgardeo.admin.portal.backend.common.constants.RequestTypes.TIER_UPDATE;
import static com.asgardeo.admin.portal.backend.common.constants.RequestTypes.USER_DELETION;

/**
 * Implementation of the API delegate interfaces for handling various operations.
 */
@Component
public class ApiImpl implements TierControllerDelegate, RequestControllerDelegate, UserControllerDellegate,
        OrganizationControllerDelegate, SalesforceControllerDelegate {

    private final ScopesConfig scopesConfig;

    private final TenantService tenantService;

    private final TierService tierService;

    private final RequestService requestService;

    private final UserService userService;

    private final SalesForceService salesForceService;

    public ApiImpl(ScopesConfig scopesConfig, TenantService tenantService, TierService tierService,
                   RequestService requestService, UserService userService,
                   SalesForceService salesForceService) {

        this.scopesConfig = scopesConfig;
        this.tenantService = tenantService;
        this.tierService = tierService;
        this.requestService = requestService;
        this.userService = userService;
        this.salesForceService = salesForceService;
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('tier').get('view'))")
    public ResponseEntity<List<TiersList>> getTiers() {

        return ResponseEntity.ok(tierService.getTiers());
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('requests_made').get('view'))")
    public ResponseEntity<RequestsListDTO> getRequestsMade(RequestSearchDTO requesterRequestBody)
            throws AdminPortalException {

        return ResponseEntity.ok(requestService.searchRequests(requesterRequestBody.getUsername(),
                requesterRequestBody.getSearchQuery(), requesterRequestBody.getStatus(), requesterRequestBody.getPage(),
                requesterRequestBody.getLimit()));
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('tier_update_request').get('view'))")
    public ResponseEntity<TierUpdateRequestDTO> getTierDetailsRequestById(String requestId)
            throws AdminPortalException {

        return ResponseEntity.ok(requestService.getTierUpdateRequestById(requestId));
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('organization_delete_request').get('view'))")
    public ResponseEntity<OrganizationDeletionRequestDTO> getTenantDetailRequest(String requestId)
            throws AdminPortalException {

        return ResponseEntity.ok(requestService.getTenantDeletionRequest(requestId));
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('user_data').get('view'))")
    public ResponseEntity<OwnerDetailsDTO> getOwnerDetails(RequestUserDTO userRequestBody) throws AdminPortalException {

        return ResponseEntity.ok(userService.getOwnerDetails(userRequestBody.getIdentifier()));
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('salesforce').get('opportunity_list'))")
    public ResponseEntity<List<SalesForceDataDTO>> getSalesforceData(String opportunityName)
            throws AdminPortalException {

        return ResponseEntity.ok(salesForceService.getSalesforceData(opportunityName));
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('user_deletion_request').get('create'))")
    public ResponseEntity<Void> createOwnerDeletionRequest(RequestCreationDTO ownerDeletionRequest)
            throws AdminPortalException {

        ObjectMapper objectMapper = new ObjectMapper();
        try {
            RequestCreationDTO requestBody =
                    objectMapper.readValue(objectMapper.writeValueAsString(ownerDeletionRequest),
                            RequestCreationDTO.class);
            if (requestService.createRequest(requestBody.getSubjectIdentifier(), USER_DELETION,
                    requestBody.getProperties())) {
                return ResponseEntity.status(HttpStatus.CREATED).build();
            }
        } catch (JsonProcessingException e) {
            throw new AdminPortalServerException(ERROR_JSON_PARSING_ERROR, e);
        }
        return ResponseEntity.badRequest().build();
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('organization_data').get('view'))")
    public ResponseEntity<List<OrganizationDetailsDTO>> getOrganizationDetails(
            identifierDTO organizationRequestBody)
            throws AdminPortalException {

        return ResponseEntity.ok(tenantService.getOrganizationDetails(organizationRequestBody.getIdentifier()));
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('organization_delete_request').get('create'))")
    public ResponseEntity<Void> createOrganizationDeletionRequest(RequestCreationDTO request)
            throws AdminPortalException {

        // get request properties and convert into json
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            List<Organization> requestedTenants = objectMapper.readValue(request.getSubjectIdentifier(),
                    objectMapper.getTypeFactory().constructCollectionType(List.class, Organization.class));
            /*
             * Tenant deletion request can have multiple tenants, so we need to create a
             * separate request for each tenant and add them to the database.
             * This is done to keep track of each tenant deletion request separately.
             */
            for (Organization tenant : requestedTenants) {
                requestService.createRequest(tenant.getOrganizationName(), ORGANIZATION_DELETION,
                        request.getProperties());
            }
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (JsonProcessingException e) {
            throw new AdminPortalServerException(ERROR_JSON_PARSING_ERROR, e);
        }
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('tier_update_request').get('create'))")
    public ResponseEntity<Void> createTierUpdateRequest(RequestCreationDTO request)
            throws AdminPortalException {

        if (requestService.createRequest(request.getSubjectIdentifier(), TIER_UPDATE, request.getProperties())) {
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('organization_tier_data').get('view'))")
    public ResponseEntity<List<TierDetailsResponseDTO>> getOrganizationTierDataList(
            identifierDTO organizationRequestBody)
            throws AdminPortalException {

        return ResponseEntity.ok(tenantService.getOrganizationTierDataList(organizationRequestBody.getIdentifier()));
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('tier_update_request').get('view'))")
    public ResponseEntity<OrganizationTierDetailsDTO> getOrganizationTierDetails(
            identifierDTO organizationRequestBody)
            throws AdminPortalException {

        return ResponseEntity.ok(tenantService.getOrganizationTierDetails(organizationRequestBody.getIdentifier()));
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('requests_made').get('delete'))")
    public ResponseEntity<Void> deleteRequest(String requestId)
            throws AdminPortalException {

        if (requestService.deleteRequestById(requestId)) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('approver').get('approve_request'))")
    public ResponseEntity<Void> approveRequest(String id, RequestApprovalDTO request) throws AdminPortalException {

        if (requestService.resolveRequest(id, request)) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.badRequest().build();
        }
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('salesforce').get('opportunity_data'))")
    public ResponseEntity<SalesforceApproverDataDTO> getSalesforceDataById(
            @NotNull @RequestParam(value = "id") String id)
            throws AdminPortalException {

        return ResponseEntity.ok(salesForceService.getSalesforceDataById(id));
    }

    @Override
    @PreAuthorize("hasAuthority(@scopesConfig.getPermissions().get('user_delete_request').get('view'))")
    public ResponseEntity<OwnerDeletionRequestDTO> getOwnerDetailsRequestById(String id)
            throws AdminPortalClientException {

        return ResponseEntity.ok(requestService.getOwnerDetailRequest(id));
    }
}

