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
 * This class represents the response model for owner deletion requests.
 */
public class OwnerDeletionRequestDTO extends RequestDTO{

    private String proofOfConsent;
    private String remarks;

    public OwnerDeletionRequestDTO() {

    }

    public String getProofOfConsent() {

        return proofOfConsent;
    }

    public void setProofOfConsent(String proofOfConsent) {

        this.proofOfConsent = proofOfConsent;
    }

    public String getRemarks() {

        return remarks;
    }

    public void setRemarks(String remarks) {

        this.remarks = remarks;
    }
}
