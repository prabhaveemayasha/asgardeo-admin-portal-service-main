/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.response;

/**
 * This class represents the response model for individual requests made by users.
 */
public class RequestDTO {

    private String id;
    private String subjectIdentifier;
    private String requestedBy;
    private String requestedDate;
    private String requestStatus;
    private String requestType;
    private String resolvedBy;
    private String resolvedDate;

    public RequestDTO() {}

    public RequestDTO(String id, String subjectIdentifier, String requestedBy, String requestedDate,
                                   String requestStatus, String requestType, String resolvedBy) {

        this.id = id;
        this.subjectIdentifier = subjectIdentifier;
        this.requestedBy = requestedBy;
        this.requestedDate = requestedDate;
        this.requestStatus = requestStatus;
        this.requestType = requestType;
        this.resolvedBy = resolvedBy;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSubjectIdentifier() {
        return subjectIdentifier;
    }

    public void setSubjectIdentifier(String subjectIdentifier) {
        this.subjectIdentifier = subjectIdentifier;
    }

    public String getRequestedBy() {
        return requestedBy;
    }

    public void setRequestedBy(String requestedBy) {
        this.requestedBy = requestedBy;
    }

    public String getRequestedDate() {
        return requestedDate;
    }

    public void setRequestedDate(String requestedDate) {
        this.requestedDate = requestedDate;
    }

    public String getRequestStatus() {
        return requestStatus;
    }

    public void setRequestStatus(String requestStatus) {
        this.requestStatus = requestStatus;
    }

    public String getRequestType() {
        return requestType;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public String getResolvedBy() {
        return resolvedBy;
    }

    public void setResolvedBy(String resolvedBy) {
        this.resolvedBy = resolvedBy;
    }

    public String getResolvedDate() {

        return resolvedDate;
    }

    public void setResolvedDate(String resolvedDate) {

        this.resolvedDate = resolvedDate;
    }
}
