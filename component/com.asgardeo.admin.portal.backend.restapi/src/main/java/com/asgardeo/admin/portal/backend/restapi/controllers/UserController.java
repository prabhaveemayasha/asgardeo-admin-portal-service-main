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
import com.asgardeo.admin.portal.backend.core.model.requests.RequestUserDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OwnerDetailsDTO;
import com.asgardeo.admin.portal.backend.restapi.delegates.UserControllerDellegate;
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

import javax.validation.Valid;

/**
 * Controller for handling user-related operations.
 */
@RestController
@RequestMapping("/api/v1/users")
@EnableMethodSecurity
public class UserController {

    private final UserControllerDellegate delegate;

    public UserController(UserControllerDellegate delegate) {

        this.delegate = delegate;
    }

    @ApiOperation(value = "Get the details of the owner", nickname = "getOwnerDetails", notes = "Get the details of the owner", response = OwnerDetailsDTO.class, authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"User",})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = OwnerDetailsDTO.class),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/.search",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.POST)
    ResponseEntity<OwnerDetailsDTO> getOwnerDetails(
            @ApiParam(value = "", required = true) @Valid @RequestBody RequestUserDTO requestBody)
            throws AdminPortalException {

        return delegate.getOwnerDetails(requestBody);
    }

    @ApiOperation(value = "Create owner deletion request.", nickname = "ownerRequest", notes = "This endpoint is used to create a owner deletion request.", authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"User",})
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "owner deletion request created"),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/delete",
            produces = {"application/json"},
            consumes = {"application/json"},
            method = RequestMethod.POST)
    ResponseEntity<Void> ownerRequest(
            @ApiParam(value = "", required = true) @Valid @RequestBody RequestCreationDTO createRequestBody)
            throws AdminPortalException {

        return delegate.createOwnerDeletionRequest(createRequestBody);
    }

}
