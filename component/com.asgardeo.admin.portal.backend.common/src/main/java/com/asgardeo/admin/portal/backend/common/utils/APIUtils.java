/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.common.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;

import java.util.UUID;

import static com.asgardeo.admin.portal.backend.common.constants.CommonConstants.CORRELATION_ID_KEY;

/**
 * Utility class for API related functions.
 */
public class APIUtils {

    private static final Logger log = LogManager.getLogger(APIUtils.class);

    private APIUtils() {

    }

    /**
     * Get correlation id from the MDC.
     * If not then generate a random UUID and return the UUID.
     *
     * @return correlation id
     */
    public static String getCorrelationID() {

        Object correlationId = ThreadContext.get(CORRELATION_ID_KEY);

        if (correlationId != null) {
            return (String) correlationId;
        }
        correlationId = UUID.randomUUID().toString();
        if (log.isDebugEnabled()) {
            log.debug(CORRELATION_ID_KEY + " not available in request. Setting correlation id to: " + correlationId);
        }
        return (String) correlationId;
    }
}
