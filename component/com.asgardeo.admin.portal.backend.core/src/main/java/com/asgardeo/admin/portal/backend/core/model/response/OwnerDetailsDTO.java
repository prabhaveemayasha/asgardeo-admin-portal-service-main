/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.response;

import com.asgardeo.admin.portal.backend.core.model.Organization;

import java.util.List;

/**
 * This class represents the response model for owner details.
 */
public class OwnerDetailsDTO {
    private String username;
    private List<Organization> associatedOrganizations;

    public OwnerDetailsDTO(String username, List<Organization> associatedOrganizations) {
        this.username = username;
        this.associatedOrganizations = associatedOrganizations;
    }

    public OwnerDetailsDTO() {


    }

    public List<Organization> getassociatedOrganizations() {
        return associatedOrganizations;
    }

    public void setassociatedOrganizations(List<Organization> associatedOrganizations) {
        this.associatedOrganizations = associatedOrganizations;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}

