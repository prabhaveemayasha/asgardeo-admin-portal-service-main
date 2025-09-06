/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.requests;

/**
 * This class represents the request body for creating a new request.
 */
public class RequestCreationDTO {

    private String subjectIdentifier;

    private String properties;

    public String getSubjectIdentifier() {

        return subjectIdentifier;
    }

    public void setSubjectIdentifier(String subjectIdentifier) {

        this.subjectIdentifier = subjectIdentifier;
    }

    public String getProperties() {

        return properties;
    }

    public void setProperties(String properties) {

        this.properties = properties;
    }
}
