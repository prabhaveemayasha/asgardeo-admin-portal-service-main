/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.constants;

/**
 * This class contains constants related to SOQL queries.
 * It provides a set of predefined SOQL queries for various operations.
 */
public class SOQLConstants {

public static final String GET_SIMILAR_ORGANIZATIONS_BY_ORGANIZATION_NAME =
                "SELECT+Id,Name,StageName,Owner.Name,Account.Name,Sales_Region__c+FROM+Opportunity+WHERE+Name+LIKE+'%:organization_name%'+LIMIT+20";

    public static final String GET_OPPORTUNITY_BY_ID =
            "SELECT+Account.Name,Account.BillingCountry,Sales_Region__c,Sub_Region__c,ARR__c,Technical_Owner__c,StageName,Owner.Name+FROM+Opportunity+WHERE+Id=':opportunity_id'";

    public static final String GET_OPPORTUNITY_NAME_BY_ID = "SELECT+Name+FROM+Opportunity+WHERE+Id=':opportunity_id'";
}
