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
import com.asgardeo.admin.portal.backend.core.model.requests.RequestApprovalDTO;
import com.asgardeo.admin.portal.backend.core.model.requests.RequestSearchDTO;
import com.asgardeo.admin.portal.backend.core.model.response.RequestsListDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationDeletionRequestDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OwnerDeletionRequestDTO;
import com.asgardeo.admin.portal.backend.core.model.response.TierUpdateRequestDTO;
import com.asgardeo.admin.portal.backend.restapi.delegates.RequestControllerDelegate;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import io.swagger.annotations.Authorization;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * Controller for handling request-related operations.
 */
@RestController
@RequestMapping("/api/v1/requests")
@EnableMethodSecurity
public class RequestController {

    private final RequestControllerDelegate delegate;

    public RequestController(@Autowired RequestControllerDelegate delegate) {

        this.delegate = delegate;
    }

    @ApiOperation(value = "get all the requests made by all requesters", nickname = "getRequestsMade", notes = "get all the requests", response = RequestsListDTO.class, authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Request",})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = RequestsListDTO.class),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/.search",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.POST)
    ResponseEntity<RequestsListDTO> getRequestsMade(
            @ApiParam(value = "", required = true) @Valid @RequestBody RequestSearchDTO requesterRequestBody)
            throws AdminPortalException {

        return delegate.getRequestsMade(requesterRequestBody);
    }

    @ApiOperation(value = "get the details of the tier update request", nickname = "getTierDetailsRequestById", notes = "get the details of the tier update request", response = TierUpdateRequestDTO.class, authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Request",})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = TierUpdateRequestDTO.class),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/tier/{id}",
            produces = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<TierUpdateRequestDTO> getTierDetailsRequestById(
            @ApiParam(value = "", required = true) @PathVariable("id") String id) throws AdminPortalException {
        return delegate.getTierDetailsRequestById(id);
    }

    @ApiOperation(value = "get the details of the organization deletion request", nickname = "getOrganizationDetailsRequestById", notes = "get the details of the organization deletion request", response = OrganizationDeletionRequestDTO.class, authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Request",})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = OrganizationDeletionRequestDTO.class),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/organization/{id}",
            produces = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<OrganizationDeletionRequestDTO> getOrganizationDetailsRequestById(
            @ApiParam(value = "", required = true) @PathVariable("id") String id)
            throws AdminPortalException {

        return delegate.getTenantDetailRequest(id);
    }

    @ApiOperation(value = "get the details of the owner deletion request", nickname = "getOwnerDetailsRequestById", notes = "get the details of the owner deletion request", response = OwnerDeletionRequestDTO.class, authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Request",})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = OwnerDeletionRequestDTO.class),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/owner/{id}",
            produces = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<OwnerDeletionRequestDTO> getOwnerDetailsRequestById(
            @ApiParam(value = "", required = true) @PathVariable("id") String id)
            throws AdminPortalClientException {

        return delegate.getOwnerDetailsRequestById(id);
    }

    @ApiOperation(value = "delete the request made by the user", nickname = "deleteRequest", notes = "delete the request made by the user", authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Request",})
    @ApiResponses(value = {
            @ApiResponse(code = 204, message = "Request deleted"),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/{id}",
            produces = {"application/json"},
            method = RequestMethod.DELETE)
    ResponseEntity<Void> deleteRequest(@ApiParam(value = "", required = true) @PathVariable("id") String id)
            throws AdminPortalException {

        return delegate.deleteRequest(id);
    }

    @ApiOperation(value = "resolves the request", nickname = "approveRequest", notes = "Resolves the request by either approving or rejecting.", authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Request",})
    @ApiResponses(value = {
            @ApiResponse(code = 204, message = "Request resolved"),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "{id}/resolve",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.PATCH)
    ResponseEntity<Void> approveRequest(@ApiParam(value = "", required = true) @PathVariable("id") String id,
                                        @ApiParam(value = "", required = true) @Valid @RequestBody RequestApprovalDTO approvalRequest)
            throws AdminPortalException {

        return delegate.approveRequest(id, approvalRequest);
    }

}
