/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.common.utils;

import com.asgardeo.admin.portal.backend.common.constants.ErrorMessage;
import com.asgardeo.admin.portal.backend.common.constants.ExternalErrorMapping;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Utility class for translating external error codes to internal error messages.
 */
public class ErrorTranslator {

    private static final Log LOG = LogFactory.getLog(ErrorTranslator.class);
    
    /**
     * Translates an external error code to the corresponding internal ErrorMessage.
     * 
     * @param externalErrorCode The external error code (e.g., "TM-1001")
     * @return The corresponding ErrorMessage or a default error message if no mapping exists
     */
    public static ErrorMessage translateExternalError(String externalErrorCode) {
        if (StringUtils.isBlank(externalErrorCode)) {
            LOG.warn("Received blank external error code to translate");
            return ErrorMessage.ERROR_FAILED_TO_FETCH_REQUEST_DATA;
        }
        
        ErrorMessage errorMessage = ExternalErrorMapping.getErrorMessageForExternalCode(externalErrorCode);
        
        if (errorMessage == null) {
            LOG.warn("No mapping found for external error code: " + externalErrorCode);
            // Default to a generic error
            return ErrorMessage.ERROR_FAILED_TO_FETCH_REQUEST_DATA;
        }
        
        return errorMessage;
    }
    
    /**
     * Translates an external error message to a formatted error response.
     * 
     * @param externalErrorCode The external error code (e.g., "TM-1001")
     * @param originalMessage The original error message from the external service
     * @return A formatted error message including both internal and external references
     */
    public static String formatTranslatedErrorMessage(String externalErrorCode, String originalMessage) {
        ErrorMessage internalError = translateExternalError(externalErrorCode);
        
        return String.format("%s (External code: %s, Internal code: %s) - %s", 
                internalError.getMessage(),
                externalErrorCode, 
                internalError.getCode(),
                originalMessage);
    }
    
    /**
     * Checks if the given external error code has a corresponding mapping.
     * 
     * @param externalErrorCode The external error code to check
     * @return true if a mapping exists, false otherwise
     */
    public static boolean hasMapping(String externalErrorCode) {
        return ExternalErrorMapping.getInternalErrorCode(externalErrorCode) != null;
    }
}
