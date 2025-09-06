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
 * This class is used to handle server-side exceptions thrown in the Admin Portal.
 * Server exceptions represent errors that occur during processing on the server side.
 */
public class AdminPortalServerException extends AdminPortalException {

    /**
     * Constructor with error message enum.
     * 
     * @param error The error message enum.
     */
    public AdminPortalServerException(ErrorMessage error) {

        super(error.getMessage(), error.getCode());
        super.setDescription(error.getDescription());
    }

    /**
     * Constructor with error message enum and format arguments.
     * 
     * @param error The error message enum.
     * @param args Arguments to format into the error description.
     */
    public AdminPortalServerException(ErrorMessage error, Object... args) {
        super(error.getMessage(), error.getCode());
        // If the description contains format specifiers, format it with the provided arguments
        if (args != null && args.length > 0) {
            String description = String.format(error.getDescription(), args);
            super.setDescription(description);
        } else {
            super.setDescription(error.getDescription());
        }
    }

    /**
     * Constructor with message.
     *
     * @param message Error message.
     */
    public AdminPortalServerException(String message) {
        super(message);
    }

    /**
     * Constructor with message and error code.
     *
     * @param message   Error message.
     * @param errorCode Error code.
     */
    public AdminPortalServerException(String message, String errorCode) {
        super(message, errorCode);
    }

    /**
     * Constructor with message, error code and cause.
     *
     * @param message   Error message.
     * @param errorCode Error code.
     * @param cause     Cause of the exception.
     */
    public AdminPortalServerException(String message, String errorCode, Throwable cause) {
        super(message, errorCode, cause);
    }
}
