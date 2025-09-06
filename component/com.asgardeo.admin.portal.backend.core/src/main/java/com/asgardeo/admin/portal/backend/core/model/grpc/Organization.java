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

import java.util.List;

/**
 * This class represents organization model to be passed to the organization creation API.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class Organization {

    @JsonProperty("name")
    private String name;

    @JsonProperty("attributes")
    private List<OrganizationAttribute> attributes;

    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public List<OrganizationAttribute> getAttributes() {

        return attributes;
    }

    public void setAttributes(List<OrganizationAttribute> attributes) {

        this.attributes = attributes;
    }
}
