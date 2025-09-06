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
import com.asgardeo.admin.portal.backend.core.model.requests.identifierDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationDetailsDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationTierDetailsDTO;
import com.asgardeo.admin.portal.backend.core.model.response.TierDetailsResponseDTO;
import io.swagger.annotations.ApiParam;
import org.springframework.http.ResponseEntity;

import java.util.List;
import javax.validation.Valid;

/**
 * Interface for handling organization-related operations.
 */
public interface OrganizationControllerDelegate {

    /**
     * Get the details of the organization.
     *
     * @param organizationRequestBody The request body containing the details of the organization.
     * @return A response entity containing the details of the organization.
     * @throws AdminPortalClientException If an error occurs while fetching the organization details.
     */
    ResponseEntity<List<OrganizationDetailsDTO>> getOrganizationDetails(
            @Valid identifierDTO organizationRequestBody)
            throws AdminPortalException;

    /**
     * Create an organization deletion request.
     *
     * @param request The request body containing the details of the organization deletion request.
     * @return A response entity indicating the status of the request creation.
     * @throws AdminPortalClientException If an error occurs while creating the request.
     */
    ResponseEntity<Void> createOrganizationDeletionRequest(RequestCreationDTO request)
            throws AdminPortalException;

    /**
     * Get the details of the organization tier data list.
     *
     * @param organizationRequestBody The request body containing the details of the organization.
     * @return A response entity containing the details of the organization tier data list.
     * @throws AdminPortalClientException If an error occurs while fetching the organization tier data list.
     */
    ResponseEntity<List<TierDetailsResponseDTO>> getOrganizationTierDataList(
            @Valid identifierDTO organizationRequestBody)
            throws AdminPortalException;

    /**
     * Get the details of the organization tier.
     *
     * @param organizationRequestBody The request body containing the details of the organization.
     * @return A response entity containing the details of the organization tier.
     * @throws AdminPortalClientException If an error occurs while fetching the organization tier details.
     */
    ResponseEntity<OrganizationTierDetailsDTO> getOrganizationTierDetails(
            @ApiParam(value = "", required = true) @Valid identifierDTO organizationRequestBody)
            throws AdminPortalException;

    /**
     * Create a tier update request.
     *
     * @param createRequestBody The request body containing the details of the tier update request.
     * @return A response entity indicating the status of the request creation.
     * @throws AdminPortalClientException If an error occurs while creating the request.
     */
    ResponseEntity createTierUpdateRequest(RequestCreationDTO createRequestBody)
            throws AdminPortalException;

}
