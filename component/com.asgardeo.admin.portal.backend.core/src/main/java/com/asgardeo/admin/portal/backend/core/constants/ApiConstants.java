/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.constants;

/**
 * This class contains the constants for the API.
 */
public class ApiConstants {

    public static final String USERNAME_ATTRIBUTE_KEY = "username";
    public static final String ORGANIZATION_NAME_ATTRIBUTE_KEY = "organizationName";
    public static final String X_AZURE_REF = "x-azure-ref";
    public static final String CORRELATION_ID_KEY = "Correlation-ID";
    public static final String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm";
    public static final String SUPER_TENANT_DOMAIN = "carbon.super";

    public static final String GET_DOMAIN = "/internal/org/tenant/domain/:tenant-domain";
    public static final String INTERNAL_ORG_USER_ASSOC = "/internal/org?username=:username";

    public static final String MEMBER = "MEMBER";
    public static final String ASSOCIATED_TENANTS = "associatedTenants";
    public static final String DOMAIN = "domain";

    private ApiConstants() {
    }
}
