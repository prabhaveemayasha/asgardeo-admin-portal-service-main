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
import com.asgardeo.admin.portal.backend.core.model.requests.RequestApprovalDTO;
import com.asgardeo.admin.portal.backend.core.model.requests.RequestSearchDTO;
import com.asgardeo.admin.portal.backend.core.model.response.RequestsListDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationDeletionRequestDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OwnerDeletionRequestDTO;
import com.asgardeo.admin.portal.backend.core.model.response.TierUpdateRequestDTO;
import org.springframework.http.ResponseEntity;

/**
 * Interface for handling request-related operations.
 */
public interface RequestControllerDelegate {

    /**
     * Get the list of requests made by all requesters.
     *
     * @param requesterRequestBody The request body containing the details of the requests to be fetched.
     * @return A response entity containing the list of requests made by all requesters.
     * @throws AdminPortalClientException If an error occurs while fetching the requests.
     */
    ResponseEntity<RequestsListDTO> getRequestsMade(RequestSearchDTO requesterRequestBody)
            throws AdminPortalException;

    /**
     * Get the details of the tier update request by ID.
     *
     * @param requestId The ID of the tier update request.
     * @return A response entity containing the details of the tier update request.
     * @throws AdminPortalClientException If an error occurs while fetching the request details.
     */
    ResponseEntity<TierUpdateRequestDTO> getTierDetailsRequestById(String requestId)
            throws AdminPortalException;

    /**
     * Get the details of the organization deletion request by ID.
     *
     * @param requestId The ID of the organization deletion request.
     * @return A response entity containing the details of the organization deletion request.
     * @throws AdminPortalClientException If an error occurs while fetching the request details.
     */
    ResponseEntity<OrganizationDeletionRequestDTO> getTenantDetailRequest(String requestId)
            throws AdminPortalException;

    /**
     * Get the details of the organization deletion request by ID.
     *
     * @param requestId The ID of the organization deletion request.
     * @return A response entity containing the details of the organization deletion request.
     */
    ResponseEntity<Void> deleteRequest(String requestId) throws AdminPortalException;

    /**
     * Approve the request by ID.
     *
     * @param id      The ID of the request to be approved.
     * @param request The request body containing the approval details.
     * @return A response entity indicating the status of the approval.
     * @throws AdminPortalClientException If an error occurs while approving the request.
     */
    ResponseEntity<Void> approveRequest(String id, RequestApprovalDTO request)
            throws AdminPortalException;

    /**
     * Get the details of the owner deletion request by ID.
     *
     * @param id The ID of the owner deletion request.
     * @return A response entity containing the details of the owner deletion request.
     */
    ResponseEntity<OwnerDeletionRequestDTO> getOwnerDetailsRequestById(String id) throws AdminPortalClientException;
}
