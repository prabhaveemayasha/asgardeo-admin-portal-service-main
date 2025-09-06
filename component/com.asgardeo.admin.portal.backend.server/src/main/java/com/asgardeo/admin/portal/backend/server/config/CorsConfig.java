/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.server.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration bean for CORS.
 */
@Configuration
@ConfigurationProperties(prefix = "admin-portal.cors")
public class CorsConfig {

    private String allowedOrigins;
    private String allowedMethods;
    private String allowedHeaders;
    private boolean allowCredentials;

    public String getAllowedOrigins() {

        return allowedOrigins;
    }

    public void setAllowedOrigins(String allowedOrigins) {

        this.allowedOrigins = allowedOrigins;
    }

    public String getAllowedMethods() {

        return allowedMethods;
    }

    public void setAllowedMethods(String allowedMethods) {

        this.allowedMethods = allowedMethods;
    }

    public boolean isAllowCredentials() {

        return allowCredentials;
    }

    public void setAllowCredentials(boolean allowCredentials) {

        this.allowCredentials = allowCredentials;
    }

    public String getAllowedHeaders() {

        return allowedHeaders;
    }

    public void setAllowedHeaders(String allowedHeaders) {

        this.allowedHeaders = allowedHeaders;
    }
}
