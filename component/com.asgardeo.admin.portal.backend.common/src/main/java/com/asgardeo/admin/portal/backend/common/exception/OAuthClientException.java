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
 * Exception class to handle OAuth related exceptions.
 */
public class OAuthClientException extends AdminPortalException {

    /**
     * Constructor with the message.
     *
     * @param message   The message to be thrown.
     * @param errorCode The error code.
     */
    public OAuthClientException(String message, String errorCode) {

        super(message, errorCode);
    }
    
    /**
     * Constructor with the message and the cause.
     *
     * @param errorMessage The error message.
     */
    public OAuthClientException(ErrorMessage errorMessage) {
        super(errorMessage.getMessage(), errorMessage.getCode());
    }
}
