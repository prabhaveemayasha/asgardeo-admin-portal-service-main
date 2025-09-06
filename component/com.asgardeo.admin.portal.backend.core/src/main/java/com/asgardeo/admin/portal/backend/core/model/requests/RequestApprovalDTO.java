/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.requests;

/**
 * This class represents the request body for approval requests.
 * It contains the status of the request and any remarks associated with it.
 */
public class RequestApprovalDTO {

    private String requestStatus;

    private String remarks;

    public String getRequestStatus() {

        return requestStatus;
    }

    public void setRequestStatus(String requestStatus) {

        this.requestStatus = requestStatus;
    }

    public String getRemarks() {

        return remarks;
    }

    public void setRemarks(String remarks) {

        this.remarks = remarks;
    }
}
