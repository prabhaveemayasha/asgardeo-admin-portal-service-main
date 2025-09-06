/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.grpc;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * This class represents tenant model with the tenant created date.
 */
public class TenantWithCreatedDate extends TenantWithID {

    @JsonProperty("createdDate")
    private String createdDate;

    public String getCreatedDate() {

        return createdDate;
    }

    public void setCreatedDate(String createdDate) {

        this.createdDate = createdDate;
    }
}
