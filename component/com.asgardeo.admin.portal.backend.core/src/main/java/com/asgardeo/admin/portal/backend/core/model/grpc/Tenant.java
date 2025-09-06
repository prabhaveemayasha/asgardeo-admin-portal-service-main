/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.grpc;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * This class represents tenant model to be passed to the tenant creation api.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Tenant {

    @JsonProperty("domain")
    private String domainName;

    @JsonProperty("owners")
    private TenantOwner[] tenantOwners;

    public String getDomainName() {

        return domainName;
    }

    public void setDomainName(String domainName) {

        this.domainName = domainName;
    }

    public TenantOwner[] getTenantOwners() {

        return tenantOwners;
    }

    public void setTenantOwners(TenantOwner[] tenantOwners) {

        this.tenantOwners = tenantOwners;
    }
}
