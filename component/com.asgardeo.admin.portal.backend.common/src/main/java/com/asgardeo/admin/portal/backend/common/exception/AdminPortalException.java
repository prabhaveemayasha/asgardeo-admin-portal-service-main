/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.common.exception;

import com.asgardeo.admin.portal.backend.common.constants.ErrorMessage;

/**
 * This class is used to handle the exceptions thrown in the Admin Portal.
 */
public class AdminPortalException extends Exception {

    private String errorCode;
    private String description;

    /**
     * Constructor with the message.
     *
     * @param message The message to be thrown.
     */
    public AdminPortalException(String message) {




        super(message);
    }

    /**
     * Constructor with message and error code.
     *
     * @param message   Error message.
     * @param errorCode Error code.
     */
    public AdminPortalException(String message, String errorCode) {




        super(message);
        this.errorCode = errorCode;
    }

    /**
     * Constructor with message, error cause and error code.
     *
     * @param message   Error message.
     * @param errorCode Error code.
     * @param cause     If any error occurred when accessing the tenant.
     */
    public AdminPortalException(String message, String errorCode, Throwable cause) {



        super(message, cause);
        this.errorCode = errorCode;
    }

    /**
     * Constructor with error message enum.
     *
     * @param error ErrorMessage enum containing code, message, and description.
     */
    public AdminPortalException(ErrorMessage error) {
        super(error.getMessage());
        this.errorCode = error.getCode();
        this.description = error.getDescription();
    }

    /**
     * Constructor with error message enum and format arguments.
     *
     * @param error ErrorMessage enum containing code, message, and description.
     * @param args Arguments to format into the error description.
     */
    public AdminPortalException(ErrorMessage error, Object... args) {
        super(error.getMessage());
        this.errorCode = error.getCode();
        
        // Format the description with the provided arguments if any
        if (args != null && args.length > 0) {
            this.description = String.format(error.getDescription(), args);
        } else {
            this.description = error.getDescription();
        }
    }

    /**
     * Constructor with error cause and error message.
     *
     * @param message Error message.
     * @param cause   If any error occurred when deleting the tenant.
     */
    public AdminPortalException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Constructor with error cause.
     *
     * @param cause If any error occurred when accessing the tenant.
     */
    public AdminPortalException(Throwable cause) {
        super(cause);
    }

    /**
     * Get the error code of the exception.
     *
     * @return The error code.
     */
    public String getErrorCode() {



        return errorCode;
    }

    /**
     * Set the error code of the exception.
     * 
     * @param errorCode The error code to set.
     */
    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    /**
     * Get the description of the exception.
     * 
     * @return The description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set the description of the exception.
     * 
     * @param description The description to set.
     */
    public void setDescription(String description) {
        this.description = description;
    }
}
