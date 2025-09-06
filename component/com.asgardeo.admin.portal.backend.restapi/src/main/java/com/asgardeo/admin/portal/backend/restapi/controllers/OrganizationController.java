/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.restapi.controllers;

import com.asgardeo.admin.portal.backend.common.exception.AdminPortalClientException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalException;
import com.asgardeo.admin.portal.backend.core.model.requests.RequestCreationDTO;
import com.asgardeo.admin.portal.backend.core.model.requests.identifierDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationDetailsDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationTierDetailsDTO;
import com.asgardeo.admin.portal.backend.core.model.response.TierDetailsResponseDTO;
import com.asgardeo.admin.portal.backend.restapi.delegates.OrganizationControllerDelegate;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import io.swagger.annotations.Authorization;
import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import javax.validation.Valid;

/**
 * Controller for handling organization-related operations.
 */
@RestController
@RequestMapping("/api/v1/organizations")
@EnableMethodSecurity
public class OrganizationController {

    private final OrganizationControllerDelegate delegate;

    public OrganizationController(OrganizationControllerDelegate delegate) {

        this.delegate = delegate;
    }

    @ApiOperation(value = "get the details of the organization details of the user", nickname = "getOrganizationDetailsByUsername", notes = "get the details of the organization details of the user", response = OrganizationDetailsDTO.class, responseContainer = "List", authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Organization",})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = OrganizationDetailsDTO.class, responseContainer = "List"),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/.search",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.POST)
    ResponseEntity<List<OrganizationDetailsDTO>> getOrganizationDetails(
            @ApiParam(value = "", required = true) @Valid @RequestBody identifierDTO organizationRequestBody)
            throws AdminPortalException {

        return delegate.getOrganizationDetails(organizationRequestBody);
    }

    @ApiOperation(value = "Create organization deletion request.", nickname = "organizationRequest", notes = "This endpoint is used to create a organization deletion request.", authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Organization",})
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "organization deletion request created"),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/delete",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.POST)
    ResponseEntity<Void> organizationRequest(
            @ApiParam(value = "", required = true) @Valid @RequestBody RequestCreationDTO createRequestBody)
            throws AdminPortalException {

        return delegate.createOrganizationDeletionRequest(createRequestBody);
    }

    @ApiOperation(value = "get the details of the organization's subscription details", nickname = "getTierDetailsById", notes = "", response = TierDetailsResponseDTO.class, responseContainer = "List", authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Organization",})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = TierDetailsResponseDTO.class, responseContainer = "List"),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/tier/.search",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.POST)
    ResponseEntity<List<TierDetailsResponseDTO>> getOrganizationTierDataList(
            @ApiParam(value = "", required = true) @Valid @RequestBody identifierDTO organizationRequestBody)
            throws AdminPortalException {

        return delegate.getOrganizationTierDataList(organizationRequestBody);
    }

    @ApiOperation(value = "get the details of the organization's subscription details", nickname = "getTierDetailsById", notes = "", response = OrganizationTierDetailsDTO.class, responseContainer = "List", authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Organization",})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = OrganizationTierDetailsDTO.class),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/tier",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.POST)
    ResponseEntity<OrganizationTierDetailsDTO> getOrganizationTierDetails(
            @ApiParam(value = "", required = true) @Valid @RequestBody identifierDTO organizationRequestBody)
            throws AdminPortalException {

        return delegate.getOrganizationTierDetails(organizationRequestBody);
    }

    @ApiOperation(value = "Create tier update request.", nickname = "tierRequest", notes = "This endpoint is used to create a tier update request.", response = String.class, authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Tier",})
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "tier update request created", response = String.class),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/tier/update",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.POST)
    ResponseEntity<String> tierRequest(
            @ApiParam(value = "", required = true) @Valid @RequestBody RequestCreationDTO createRequestBody)
            throws AdminPortalException {

        return delegate.createTierUpdateRequest(createRequestBody);
    }

}
