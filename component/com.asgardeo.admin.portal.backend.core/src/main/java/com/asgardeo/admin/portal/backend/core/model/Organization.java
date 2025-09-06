/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Objects;

/**
 * This class represents a tenant associated with a user.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Organization {

    private String organizationId;
    private String ownerName;
    private String organizationName;
    private String associationType;

    public Organization() {
    }

    public Organization(String organizationName, String associationType) {
        this.organizationName = organizationName;
        this.associationType = associationType;
    }

    public String getAssociationType() {
        return associationType;
    }

    public void setAssociationType(String associationType) {
        this.associationType = associationType;
    }

    public String getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(String organizationId) {
        this.organizationId = organizationId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public Organization(String organizationId, String ownerName, String organizationName, String associationType) {
        this.organizationId = organizationId;
        this.ownerName = ownerName;
        this.organizationName = organizationName;
        this.associationType = associationType;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Organization tenant = (Organization) obj;
        return Objects.equals(organizationId, tenant.organizationId) &&
                Objects.equals(ownerName, tenant.ownerName) &&
                Objects.equals(organizationName, tenant.organizationName) &&
                Objects.equals(associationType, tenant.associationType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(organizationId, ownerName, organizationName, associationType);
    }

}
