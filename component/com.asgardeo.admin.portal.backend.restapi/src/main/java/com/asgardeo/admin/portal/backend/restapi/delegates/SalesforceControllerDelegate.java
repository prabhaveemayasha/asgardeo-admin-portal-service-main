/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.restapi.delegates;

import com.asgardeo.admin.portal.backend.common.exception.AdminPortalClientException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalException;
import com.asgardeo.admin.portal.backend.core.model.response.SalesForceDataDTO;
import com.asgardeo.admin.portal.backend.core.model.response.SalesforceApproverDataDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

import javax.validation.constraints.NotNull;

/**
 * Interface for handling Salesforce-related operations.
 */
public interface SalesforceControllerDelegate {

    /**
     * Returns a list of oportunities from Salesforce. which is likely to be the param
     *
     * @param opportunityName The ID of the owner deletion request.
     * @return A response entity containing the details of the owner deletion request.
     */
    ResponseEntity<List<SalesForceDataDTO>> getSalesforceData(
            @NotNull @RequestParam(value = "opportunityName", required = true) String opportunityName)
            throws AdminPortalException;

    /**
     * Approve the request by ID.
     *
     * @param id The ID of the request to be approved.
     * @return A response entity indicating the status of the approval.
     * @throws AdminPortalClientException If an error occurs while approving the request.
     */
    ResponseEntity<SalesforceApproverDataDTO> getSalesforceDataById(
            @NotNull @RequestParam(value = "id", required = true) String id)
            throws AdminPortalException;
}
