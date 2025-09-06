/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.restapi.controllers;

import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

/**
 * Controller for handling health check requests.
 */
@RestController
@RequestMapping("/api/v1")
public class HealthController {

    @ApiOperation(value = "", nickname = "healthCheck", notes = "", response = Map.class, tags = {"Health"})
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "OK", response = Map.class)})
    @RequestMapping(value = "/health",
            method = RequestMethod.GET)
    public ResponseEntity<Map<String, String>> healthCheck() {

        Map<String, String> status = new HashMap<>();
        status.put("service", "Asgardeo Admin Portal");
        status.put("status", "UP");
        status.put("timestamp", Instant.now().toString());

        return ResponseEntity.ok(status);
    }
}
