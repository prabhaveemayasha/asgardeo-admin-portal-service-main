/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.response;

import com.asgardeo.admin.portal.backend.core.model.Organization;

/**
 * This class represents the response for organization deletion request.
 */
public class OrganizationDeletionRequestDTO extends RequestDTO{

    private String remarks;

    private Organization organizationForDeletion;

    private String customerConsent;

    public OrganizationDeletionRequestDTO(String remarks, Organization organizationForDeletion, String customerConsent) {

        this.remarks = remarks;
        this.organizationForDeletion = organizationForDeletion;
        this.customerConsent = customerConsent;
    }

    public OrganizationDeletionRequestDTO(String id, String subjectIdentifier, String requestedBy,
                                               String requestedDate, String requestStatus, String requestType,
                                               String resolvedBy, String remarks, Organization organizationForDeletion,
                                               String customerConsent) {

        super(id, subjectIdentifier, requestedBy, requestedDate, requestStatus, requestType, resolvedBy);
        this.remarks = remarks;
        this.organizationForDeletion = organizationForDeletion;
        this.customerConsent = customerConsent;
    }

    public OrganizationDeletionRequestDTO() {
    }

    public String getRemarks() {

        return remarks;
    }

    public void setRemarks(String remarks) {

        this.remarks = remarks;
    }

    public Organization getOrganizationForDeletion() {

        return organizationForDeletion;
    }

    public void setOrganizationForDeletion(Organization organizationForDeletion) {

        this.organizationForDeletion = organizationForDeletion;
    }

    public String getCustomerConsent() {

        return customerConsent;
    }

    public void setCustomerConsent(String customerConsent) {

        this.customerConsent = customerConsent;
    }
}
