/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.restapi.error;

import com.asgardeo.admin.portal.backend.common.exception.AdminPortalClientException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalServerException;
import com.asgardeo.admin.portal.backend.common.model.ApiError;

import org.apache.commons.logging.Log;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Global exception handler for the Admin Portal API.
 * Maps exceptions to standardized API error responses.
 */
@RestControllerAdvice
public class APIErrorExceptionMapper extends ResponseEntityExceptionHandler {

    Log LOG = org.apache.commons.logging.LogFactory.getLog(APIErrorExceptionMapper.class);

    /**
     * Handle AdminPortalClientException by converting it to a standardized API error response.
     *
     * @param e The AdminPortalClientException being handled
     * @return ResponseEntity with structured error information
     */

    //TODO: check and remove logging for client errors
    @ExceptionHandler(AdminPortalClientException.class)
    protected ResponseEntity<Object> handleAdminPortalException(AdminPortalClientException e) {

        ApiError apiError = new ApiError();
        
        // Set error code from exception
        if (e.getErrorCode() != null && !e.getErrorCode().isEmpty()) {
            apiError.setCode(e.getErrorCode());
        } else {
            apiError.setCode("CLIENT_ERROR");
        }
        
        // Set error message from exception
        if (e.getMessage() != null && !e.getMessage().isEmpty()) {
            apiError.setMessage(e.getMessage());
        } else {
            apiError.setMessage("Client request error");
        }
        
        // Use the description field if available, otherwise try to get it from cause
        if (e.getDescription() != null && !e.getDescription().isEmpty()) {
            apiError.setDescription(e.getDescription());
        } else if (e.getCause() != null && e.getCause().getMessage() != null) {
            apiError.setDescription(e.getCause().getMessage());
        }
        
        LOG.warn("Client exception occurred: " + e.getMessage(), e);
        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }
    
    /**
     * Handle AdminPortalServerException by converting it to a standardized API error response.
     *
     * @param e The AdminPortalServerException being handled
     * @return ResponseEntity with structured error information
     */
    @ExceptionHandler(AdminPortalServerException.class)
    protected ResponseEntity<Object> handleAdminPortalServerException(AdminPortalServerException e) {

        ApiError apiError = new ApiError();
        LOG.error("Server exception occurred: " + e.getMessage(), e);
        
        // Set error code from exception
        if (e.getErrorCode() != null && !e.getErrorCode().isEmpty()) {
            apiError.setCode(e.getErrorCode());
        } else {
            apiError.setCode("ADMIN_PORTAL_PROCESSING_ERROR");
        }
        
        // Set error message from exception
        if (e.getMessage() != null && !e.getMessage().isEmpty()) {
            apiError.setMessage(e.getMessage());
        } else {
            apiError.setMessage("An internal processing error occurred");
        }
        
        // Use the description field if available, otherwise try to get it from cause
        if (e.getDescription() != null && !e.getDescription().isEmpty()) {
            apiError.setDescription(e.getDescription());
        } else if (e.getCause() != null && e.getCause().getMessage() != null) {
            apiError.setDescription(e.getCause().getMessage());
        } else {
            apiError.setDescription("The system encountered an unexpected error while processing your request");
        }
        
        return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(AuthorizationDeniedException.class)
    protected ResponseEntity<Object> handleAuthorizationDeniedException(AuthorizationDeniedException e) {

        ApiError apiError = new ApiError();
        LOG.error("Authorization exception occurred: " + e.getMessage(), e);
        apiError.setCode("AUTHORIZATION_DENIED");
        apiError.setMessage("Authorization denied");
        apiError.setDescription("You do not have permission to access this resource");
        return new ResponseEntity<>(apiError, HttpStatus.UNAUTHORIZED);
    }

    /**
     * Handle generic exceptions by converting them to a standardized API error response.
     *
     * @param e The Exception being handled
     * @return ResponseEntity with structured error information
     */
    @ExceptionHandler(Exception.class)
    protected ResponseEntity<Object> handleException(Exception e) {
        ApiError apiError = new ApiError();
        LOG.error("Unexpected exception occurred: " + e.getMessage(), e);
        apiError.setCode("UNEXPECTED_ERROR");
        apiError.setMessage("An unexpected error occurred");
        apiError.setDescription(e.getMessage());
        return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
