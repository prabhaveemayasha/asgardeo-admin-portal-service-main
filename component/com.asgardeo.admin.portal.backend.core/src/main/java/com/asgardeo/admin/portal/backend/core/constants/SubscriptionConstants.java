/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.constants;

import java.util.Map;

/**
 * This class contains constants related to subscription attributes.
 * It provides a mapping of attribute names to their corresponding quota names.
 */
public class SubscriptionConstants {

    public static final Map<String, String> ATTRIBUTE_MAP = Map.of(

            "mauCount", "mau_quota",
            "serviceProviderCount", "sp_quota",
            "idpCount", "idp_quota",
            "subOrgCount", "sub_org_quota",
            "supportLevel", "support_level"
                                                                  );

    public static final String MAU_COUNT = "mauCount";
    public static final String SERVICE_PROVIDER_COUNT = "serviceProviderCount";
    public static final String IDP_COUNT = "idpCount";
    public static final String SUB_ORG_COUNT = "subOrgCount";
    public static final String SUPPORT_LEVEL = "supportLevel";

    public static final String TIER = "tier";
    public static final String SUBSCRIPTION_DETAILS = "subscriptionDetails";
    public static final String USECASE = "usecase";
}
