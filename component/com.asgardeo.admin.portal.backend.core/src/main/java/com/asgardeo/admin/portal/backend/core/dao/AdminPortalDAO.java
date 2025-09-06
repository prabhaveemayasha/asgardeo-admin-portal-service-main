/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.dao;

import com.asgardeo.admin.portal.backend.common.exception.AdminPortalServerException;
import com.asgardeo.admin.portal.backend.core.model.Request;
import com.asgardeo.admin.portal.backend.core.model.response.RequestsListDTO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Unified interface for managing all database operations in the Admin Portal.
 * This interface combines request and approver related operations to provide a single point of access.
 */
public interface AdminPortalDAO {
    
    /**
     * Adds a new request to the database
     * 
     * @param requestUserId ID of the user making the request
     * @param requestType Type of the request
     * @param requestIdentifier Identifier for the request (e.g., tenant name)
     * @param requestStatus Status of the request (e.g., pending, approved, rejected)
     * @param requestProperties Additional properties for the request in JSON format
     * @return int indicating success (1) or failure (0)
     */
    int addRequest(String requestUserId, String requestType, String requestIdentifier, String requestStatus, String requestProperties);

    /**
     * Updates the status of an existing request
     * 
     * @param requestId UUID of the request
     * @param requestStatus New status for the request
     * @throws AdminPortalServerException If the update operation fails
     */
    void updateRequestStatus(String requestId, String requestStatus) throws AdminPortalServerException;

    /**
     * Searches for requests with filtering, pagination and search capabilities
     * 
     * @param username Username to filter by (optional)
     * @param searchQuery Search term to filter results (optional)
     * @param page Page number for pagination (0-based)
     * @param limit Maximum number of results per page
     * @param status Status to filter by (optional)
     * @return Response containing list of requests and total count
     * @throws AdminPortalServerException If the search operation fails
     */
    RequestsListDTO findRequests(String username, String searchQuery, int page, int limit, String status)
            throws AdminPortalServerException;

    /**
     * Gets organization deletion requests for a specific tenant
     * 
     * @param tenantName Name of the tenant
     * @return List of existing deletion requests for the tenant
     */
    List<Request> getOrganizationDeletionRequestsByName(String tenantName);

    /**
     * Gets a specific request by its ID
     *
     * @param requestId ID of the request
     * @return Request with the specified ID if found
     */
    Optional<Request> getRequestById(String requestId);

    /**
     * Deletes a request by its ID
     * 
     * @param requestId UUID of the request to delete
     * @return true if deletion was successful, false otherwise
     */
    boolean deleteRequestById(String requestId);

    /**
     * Gets existing tier update requests for a specific identifier
     * 
     * @param requestIdentifier Identifier to check for (e.g., organization name)
     * @return List of existing tier update requests
     */
    List<Request> getExistingTierRequestsByName(String requestIdentifier);
    
    /**
     * Adds an approver to a request
     *
     * @param requestId ID of the request
     * @param approverId ID of the approving user
     * @return int indicating success (1) or failure (0)
     */
    int setApprover(String requestId, String approverId);

    /**
     * Gets the username of the approver for a specific request
     * 
     * @param requestId ID of the request
     * @return Username of the approver
     */
    String getApprover(String requestId);

    /**
     * Gets the remarks associated with a request
     * 
     * @param requestId ID of the request
     * @return Remarks text
     */
    String getRemarks(String requestId);

    /**
     * Adds remarks to a request
     * 
     * @param requestId ID of the request
     * @param username Username of the user adding remarks
     * @param remarks The remarks text
     * @return int indicating success (1) or failure (0)
     */
    int addRemarks(String requestId, String username, String remarks);

    /**
     * Gets a list of requests associated with a specific identifier
     *
     * @param subjectIdentifier Identifier to check for (e.g., organization name)
     * @param requestType Type of the request (e.g., tenant_deletion, tier_update, etc.)
     * @return List of requests associated with the identifier
     */
    List<Request> getRequestByIdentifer(String subjectIdentifier, String requestType);
}