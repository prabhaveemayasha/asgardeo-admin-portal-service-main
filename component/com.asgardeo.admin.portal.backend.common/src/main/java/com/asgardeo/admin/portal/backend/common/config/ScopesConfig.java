/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.common.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Configuration bean for scopes.
 */
@Component
@ConfigurationProperties(prefix = "scopes")
public class ScopesConfig {

    private Map<String, Map<String, String>> permissions;

    /**
     * Get the permissions.
     *
     * @return Permissions.
     */
    public Map<String, Map<String, String>> getPermissions() {

        return permissions;
    }

    /**
     * Set the permissions.
     *
     * @param permissions Permissions.
     */
    public void setPermissions(Map<String, Map<String, String>> permissions) {

        this.permissions = permissions;
    }
}
