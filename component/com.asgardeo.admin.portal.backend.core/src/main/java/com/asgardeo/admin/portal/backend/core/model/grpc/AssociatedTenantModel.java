/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.grpc;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * This model class represents the associated tenant.
 */
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class AssociatedTenantModel {

    private String id;
    private String domain;
    private String associationType;
    private Boolean _default;
    private String adu;
    private String consoleHostname;

    /**
     * Unique id of the tenant.
     **/
    public AssociatedTenantModel id(String id) {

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
     * Domain name of the tenant.
     **/
    public AssociatedTenantModel domain(String domain) {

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
     * Tenant association type.
     **/
    public AssociatedTenantModel associationType(String associationType) {

        this.associationType = associationType;
        return this;
    }

    @JsonProperty("associationType")
    public String getAssociationType() {
        return associationType;
    }
    public void setAssociationType(String associationType) {
        this.associationType = associationType;
    }

    /**
     * Whether this is the default tenant.
     **/
    public AssociatedTenantModel _default(Boolean _default) {

        this._default = _default;
        return this;
    }

    @JsonProperty("default")
    public Boolean getDefault() {
        return _default;
    }
    public void setDefault(Boolean _default) {
        this._default = _default;
    }

    /**
    * ADU which the tenant is resides
    **/
    public AssociatedTenantModel adu(String adu) {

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

    /**
     * Console hostname
     **/
    public AssociatedTenantModel consoleHostname(String consoleHostname) {

        this.consoleHostname = consoleHostname;
        return this;
    }

    @JsonProperty("consoleHostname")
    public String getConsoleHostname() {
        return consoleHostname;
    }
    public void setConsoleHostname(String consoleHostname) {
        this.consoleHostname = consoleHostname;
    }



    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AssociatedTenantModel associatedTenantModel = (AssociatedTenantModel) o;
        return Objects.equals(this.id, associatedTenantModel.id) &&
            Objects.equals(this.domain, associatedTenantModel.domain) &&
            Objects.equals(this.associationType, associatedTenantModel.associationType) &&
            Objects.equals(this._default, associatedTenantModel._default) &&
            Objects.equals(this.adu, associatedTenantModel.adu) &&
            Objects.equals(this.consoleHostname, associatedTenantModel.consoleHostname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, domain, associationType, _default, adu, consoleHostname);
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("class AssociatedTenantModel {\n");

        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    domain: ").append(toIndentedString(domain)).append("\n");
        sb.append("    associationType: ").append(toIndentedString(associationType)).append("\n");
        sb.append("    _default: ").append(toIndentedString(_default)).append("\n");
        sb.append("    adu: ").append(toIndentedString(adu)).append("\n");
        sb.append("    consoleHostname: ").append(toIndentedString(consoleHostname)).append("\n");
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

