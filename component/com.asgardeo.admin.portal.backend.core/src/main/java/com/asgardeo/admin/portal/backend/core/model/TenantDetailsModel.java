/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model;

import java.util.Objects;

/**
 * This class represents the details of a tenant.
 */
public class TenantDetailsModel {
  
    private String id;
    private String domain;
    private String owner;

    /**
    * Unique id of the tenant.
    **/
    public TenantDetailsModel id(String id) {

        this.id = id;
        return this;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    /**
    * Domain name of the tenant.
    **/
    public TenantDetailsModel domain(String domain) {

        this.domain = domain;
        return this;
    }
    

    public String getDomain() {
        return domain;
    }
    public void setDomain(String domain) {
        this.domain = domain;
    }

    /**
    * Tenant association type.
    **/
    public TenantDetailsModel owner(String owner) {

        this.owner = owner;
        return this;
    }
    

    public String getOwner() {
        return owner;
    }
    public void setOwner(String owner) {
        this.owner = owner;
    }



    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TenantDetailsModel tenantDetailsModel = (TenantDetailsModel) o;
        return Objects.equals(this.id, tenantDetailsModel.id) &&
            Objects.equals(this.domain, tenantDetailsModel.domain) &&
            Objects.equals(this.owner, tenantDetailsModel.owner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, domain, owner);
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("class TenantDetailsModel {\n");
        
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    domain: ").append(toIndentedString(domain)).append("\n");
        sb.append("    owner: ").append(toIndentedString(owner)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
    * Convert the given object to string with each line indented by 4 spaces
    * (except the first line).
    */
    private String toIndentedString(Object o) {

        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n");
    }
}

