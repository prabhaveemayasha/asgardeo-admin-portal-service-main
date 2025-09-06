/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.restapi.controllers;

import com.asgardeo.admin.portal.backend.common.exception.AdminPortalClientException;
import com.asgardeo.admin.portal.backend.core.model.TiersList;
import com.asgardeo.admin.portal.backend.restapi.delegates.TierControllerDelegate;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import io.swagger.annotations.Authorization;
import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controller for handling tier-related operations.
 */
@RestController
@RequestMapping("/api/v1/tiers")
@EnableMethodSecurity
public class TierController {

    private final TierControllerDelegate delegate;

    public TierController(TierControllerDelegate delegate) {

        this.delegate = delegate;
    }

    @ApiOperation(value = "get the tiers that are supported by subscription service", nickname = "getTiers", notes = "get the details of the tiers that are supported by subscription service", response = TiersList.class, responseContainer = "List", authorizations = {
            @Authorization(value = "bearerAuth")
    }, tags = {"Tier",})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = TiersList.class, responseContainer = "List"),
            @ApiResponse(code = 401, message = "Unauthorized"),
            @ApiResponse(code = 403, message = "Resource Forbidden"),
            @ApiResponse(code = 404, message = "Not Found"),
            @ApiResponse(code = 500, message = "Internal Server Error", response = AdminPortalClientException.class)})
    @RequestMapping(
            produces = {"application/json"},
            method = RequestMethod.GET)
    public ResponseEntity<List<TiersList>> getTiers() {

        return delegate.getTiers();
    }

}
