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
import com.asgardeo.admin.portal.backend.core.model.response.SalesForceDataDTO;
import com.asgardeo.admin.portal.backend.core.model.response.SalesforceApproverDataDTO;
import com.asgardeo.admin.portal.backend.restapi.delegates.SalesforceControllerDelegate;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import io.swagger.annotations.Authorization;
import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

/**
 * Controller for handling Salesforce-related operations.
 */
@RestController
@RequestMapping("/api/v1/salesforce")
@EnableMethodSecurity
public class SalesForceController {

    private final SalesforceControllerDelegate delegate;

    public SalesForceController(SalesforceControllerDelegate delegate) {

        this.delegate = delegate;
    }

    @ApiOperation(value = "get the salesforce data", nickname = "getSalesforceData", notes = "This will return a list of salesforce data which is related to the opportunity name", response = SalesForceDataDTO.class, responseContainer = "List", authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Salesforce",})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = SalesForceDataDTO.class, responseContainer = "List")})
    @RequestMapping(value = "",
            produces = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<List<SalesForceDataDTO>> getSalesforceData(
            @NotNull @ApiParam(required = true) @Valid @RequestParam(value = "opportunityName") String opportunityName)
            throws AdminPortalException {

        return delegate.getSalesforceData(opportunityName);
    }

    @ApiOperation(value = "get the salesforce data by id", nickname = "getSalesforceDataById", notes = "get the salesforce data by id", response = SalesforceApproverDataDTO.class, authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Salesforce",})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = SalesforceApproverDataDTO.class),
            @ApiResponse(code = 400, message = "Invalid Input Request", response = AdminPortalClientException.class),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(value = "/{id}",
            produces = {"application/json"},
            method = RequestMethod.GET)
    ResponseEntity<SalesforceApproverDataDTO> getSalesforceDataById(
            @ApiParam(required = true) @PathVariable("id") String id)
            throws AdminPortalException {

        return delegate.getSalesforceDataById(id);
    }
}
