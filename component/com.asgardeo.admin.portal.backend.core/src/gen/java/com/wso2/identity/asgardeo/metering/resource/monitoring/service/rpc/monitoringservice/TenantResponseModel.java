/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.wso2.identity.asgardeo.metering.resource.monitoring.service.rpc.monitoringservice;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;


public class TenantResponseModel  {

    private String id;
    private String domain;
    private String adu;

    /**
     * tenant id of the tenant.
     **/
    public TenantResponseModel id(String id) {

        this.id = id;
        return this;
    }

    @JsonProperty("id")
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Tenant domain of the tenant.
     **/
    public TenantResponseModel domain(String domain) {

        this.domain = domain;
        return this;
    }

    @JsonProperty("domain")
    public String getDomain() {
        return domain;
    }
    public void setDomain(String domain) {
        this.domain = domain;
    }

    /**
    * ADU which the tenant resides
    **/
    public TenantResponseModel adu(String adu) {

        this.adu = adu;
        return this;
    }
    
    @JsonProperty("adu")
    public String getAdu() {
        return adu;
    }
    public void setAdu(String adu) {
        this.adu = adu;
    }



    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TenantResponseModel tenantResponseModel = (TenantResponseModel) o;
        return Objects.equals(this.id, tenantResponseModel.id) &&
            Objects.equals(this.domain, tenantResponseModel.domain) &&
            Objects.equals(this.adu, tenantResponseModel.adu);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, domain, adu);
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("class TenantResponseModel {\n");

        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    domain: ").append(toIndentedString(domain)).append("\n");
        sb.append("    adu: ").append(toIndentedString(adu)).append("\n");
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
