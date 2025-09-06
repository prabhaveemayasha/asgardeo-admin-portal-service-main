/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * This class represents the response for getting organization details.
 */
public class OrganizationDetailsDTO {
    @JsonProperty("organizationId")
    private String organizationId;

    @JsonProperty("ownerName")
    private String ownerName;

    @JsonProperty("organizationName")
    private String organizationName;

    @JsonProperty("associationType")
    private String associationType;

    @JsonProperty("existingRequests")
    private List<String> existingRequests = null;

    public OrganizationDetailsDTO(String organizationId, String ownerName, String organizationName,
                                          String associationType) {

        this.organizationId = organizationId;
        this.ownerName = ownerName;
        this.organizationName = organizationName;
        this.associationType = associationType;
    }


    public OrganizationDetailsDTO(String organizationId, String ownerName, String organizationName,
                                          String associationType, List<String> existingRequests) {

        this.organizationId = organizationId;
        this.ownerName = ownerName;
        this.organizationName = organizationName;
        this.associationType = associationType;
        this.existingRequests = existingRequests;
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

    public String getAssociationType() {

        return associationType;
    }

    public void setAssociationType(String associationType) {

        this.associationType = associationType;
    }

    public List<String> getExistingRequests() {

        return existingRequests;
    }

    public void setExistingRequests(List<String> existingRequests) {

        this.existingRequests = existingRequests;
    }
}
