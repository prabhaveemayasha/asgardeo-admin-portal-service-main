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
import com.asgardeo.admin.portal.backend.core.model.requests.RequestCreationDTO;
import com.asgardeo.admin.portal.backend.core.model.requests.RequestUserDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OwnerDetailsDTO;
import org.springframework.http.ResponseEntity;

/**
 * Interface for handling user-related operations.
 */
public interface UserControllerDellegate {

    /**
     * Get the details of the owner deletion request by ID.
     *
     * @param userRequestBody The ID of the owner deletion request.
     * @return A response entity containing the details of the owner deletion request.
     */
    ResponseEntity<OwnerDetailsDTO> getOwnerDetails(RequestUserDTO userRequestBody)
            throws AdminPortalException;

    /**
     * Create an owner deletion request.
     *
     * @param ownerDeletionRequest The request body containing the details of the owner deletion request.
     * @return A response entity indicating the status of the request creation.
     * @throws AdminPortalClientException If an error occurs while creating the request.
     */
    ResponseEntity createOwnerDeletionRequest(RequestCreationDTO ownerDeletionRequest) throws
            AdminPortalException;
}
