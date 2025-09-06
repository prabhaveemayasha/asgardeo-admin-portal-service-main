/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.services;

import com.asgardeo.admin.portal.backend.common.config.ScopesConfig;
import com.asgardeo.admin.portal.backend.common.constants.ErrorMessage;
import com.asgardeo.admin.portal.backend.common.constants.RequestTypes;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalClientException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalServerException;
import com.asgardeo.admin.portal.backend.common.utils.CommonUtils;
import com.asgardeo.admin.portal.backend.core.constants.RequestConstants;
import com.asgardeo.admin.portal.backend.core.constants.SalesForceConstants;
import com.asgardeo.admin.portal.backend.core.dao.AdminPortalDAO;
import com.asgardeo.admin.portal.backend.core.model.Organization;
import com.asgardeo.admin.portal.backend.core.model.Request;
import com.asgardeo.admin.portal.backend.core.model.SubscriptionDetails;
import com.asgardeo.admin.portal.backend.core.model.TenantDetailsModel;
import com.asgardeo.admin.portal.backend.core.model.requests.RequestApprovalDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OrganizationDeletionRequestDTO;
import com.asgardeo.admin.portal.backend.core.model.response.OwnerDeletionRequestDTO;
import com.asgardeo.admin.portal.backend.core.model.response.RequestDTO;
import com.asgardeo.admin.portal.backend.core.model.response.RequestsListDTO;
import com.asgardeo.admin.portal.backend.core.model.response.TierUpdateRequestDTO;
import com.asgardeo.admin.portal.backend.core.services.subscription.SubscriptionService;
import com.asgardeo.admin.portal.backend.core.utils.SecurityUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.Optional;

import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_ORGANIZATION_DELETION_REQUEST_ALL_READY_EXISTS;
import static com.asgardeo.admin.portal.backend.core.constants.ApiConstants.MEMBER;
import static com.asgardeo.admin.portal.backend.core.constants.SubscriptionConstants.IDP_COUNT;
import static com.asgardeo.admin.portal.backend.core.constants.SubscriptionConstants.MAU_COUNT;
import static com.asgardeo.admin.portal.backend.core.constants.SubscriptionConstants.SERVICE_PROVIDER_COUNT;
import static com.asgardeo.admin.portal.backend.core.constants.SubscriptionConstants.SUBSCRIPTION_DETAILS;
import static com.asgardeo.admin.portal.backend.core.constants.SubscriptionConstants.SUB_ORG_COUNT;
import static com.asgardeo.admin.portal.backend.core.constants.SubscriptionConstants.SUPPORT_LEVEL;
import static com.asgardeo.admin.portal.backend.core.constants.SubscriptionConstants.TIER;
import static com.asgardeo.admin.portal.backend.core.constants.SubscriptionConstants.USECASE;

/**
 * Service class for handling request related operations.
 */
@Service
public class RequestService {

    private static final Logger log = LogManager.getLogger(RequestService.class);

    @Autowired
    private AdminPortalDAO adminPortalDAO;

    @Autowired
    private TenantService tenantService;

    @Autowired
    private SubscriptionService subscriptionService;

    @Autowired
    private SalesForceService salesForceService;

    @Autowired
    private UserService userService;

    @Autowired
    private ScopesConfig scopesConfig;


    /**
     * Get the list of requests made by a user.
     * Note: `username`, `searchQuery`, and `status` can be nullable.
     *
     * @param username    The username of the user.
     * @param searchQuery The search query to filter requests.
     * @param status      The status of the requests to filter.
     * @param page        The page number for pagination.
     * @param limit       The number of requests per page.
     * @return RequestsListDTO containing list of requests matching the search criteria
     * @throws AdminPortalException If there's a client error with the request
     */
    public RequestsListDTO searchRequests(String username, String searchQuery, String status, Integer page,
                                          Integer limit)
            throws AdminPortalException {
        if(log.isDebugEnabled()) {
            log.debug("Searching requests with username: {}, query: {}, status: {}, page: {}, limit: {}",
                 username, searchQuery, status, page, limit);
        }
        try {
            return adminPortalDAO.findRequests(username, searchQuery, page, limit != null ? limit : 10, status);
        } catch (IllegalArgumentException e) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_INVALID_REQUEST_PARAMETERS, e);
        } catch (RuntimeException e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_FETCH_REQUEST_DATA, e);
        }
    }

    /**
     * Get the details of a specific tier update request by its ID.
     *
     * @param requestId The ID of the request.
     * @return The details of the tier update request.
     * @throws AdminPortalClientException If a client error occurs while fetching
     *                                    the request details.
     */
    public TierUpdateRequestDTO getTierUpdateRequestById(String requestId) throws AdminPortalException {
        if (log.isDebugEnabled()) {
            log.debug("Getting tier update request details for ID: {}", requestId);
        }
        validateRequestId(requestId);

        TierUpdateRequestDTO response = new TierUpdateRequestDTO();

        try {
            Request request = getRequestOrThrow(requestId);
            JsonNode jsonNode = parseRequestProperties(request);

            populateSalesforceOpportunityInfo(jsonNode, response);
            populateBasicRequestInfo(request, response);
            populateRequestResolutionInfo(requestId, request, response);
            populateTierSubscriptionDetails(jsonNode, request, response);
            populateRequestMetadata(request, response);
            populateOwnerInfo(request.getRequestIdentifier(), response);

            return response;
        } catch (JsonProcessingException e) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_JSON_PARSING_ERROR, e);
        } catch (AdminPortalServerException e) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_NON_EXISTING_TENANT_DOMAIN, e);
        }
    }

    /**
     * Get the details of a specific tenant deletion request by its ID.
     *
     * @param requestId The ID of the request.
     * @return The details of the tenant deletion request.
     * @throws AdminPortalClientException If a client error occurs while fetching
     *                                    the request details.
     */
    public OrganizationDeletionRequestDTO getTenantDeletionRequest(String requestId) throws AdminPortalException {

        validateRequestId(requestId);

        OrganizationDeletionRequestDTO response = new OrganizationDeletionRequestDTO();

        try {
            Request request = getRequestOrThrow(requestId);
            JsonNode jsonNode = parseRequestProperties(request);

            populateOrganizationInfo(request.getRequestIdentifier(), response);

            String proofOfConsent = jsonNode.get(RequestConstants.PROOF_OF_CONSENT).asText();
            response.setCustomerConsent(proofOfConsent);

            populateBasicRequestInfo(request, response);
            populateRequestResolutionInfo(requestId, request, response);
            populateRequestMetadata(request, response);

        } catch (JsonProcessingException e) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_JSON_PARSING_ERROR);
        }
        return response;
    }

    /**
     * Get the details of a specific owner deletion request by its ID.
     *
     * @param requestId The ID of the request.
     * @return The details of the owner deletion request.
     * @throws AdminPortalClientException If a client error occurs while fetching
     *                                    the request details.
     */
    public OwnerDeletionRequestDTO getOwnerDetailRequest(String requestId) throws AdminPortalClientException {

        validateRequestId(requestId);

        OwnerDeletionRequestDTO response = new OwnerDeletionRequestDTO();

        try {
            Request request = getRequestOrThrow(requestId);
            JsonNode jsonNode = parseRequestProperties(request);

            String proofOfConsent = jsonNode.get(RequestConstants.PROOF_OF_CONSENT).asText();
            String remark = jsonNode.has(RequestConstants.REMARK) ? jsonNode.get(RequestConstants.REMARK).asText() : "";

            response.setProofOfConsent(proofOfConsent);
            response.setRemarks(remark);

            populateBasicRequestInfo(request, response);
            populateRequestResolutionInfo(requestId, request, response);
            populateRequestMetadata(request, response);

        } catch (JsonProcessingException e) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_JSON_PARSING_ERROR, e);
        }
        return response;
    }

    /**
     * Approve or reject a request based on the request ID and request body.
     *
     * @param id      The request ID.
     * @param request The request body containing the approval status and remarks.
     * @return true if the request is approved or rejected successfully, false
     * otherwise.
     * @throws AdminPortalClientException If an error occurs while processing the request.
     */
    public boolean resolveRequest(String id, RequestApprovalDTO request)
            throws AdminPortalException {

        Request requestDetails = getPendingRequestById(id);

        String requestType = requestDetails.getRequestType();
        String requestStatus = request.getRequestStatus();
        String username = SecurityUtil.getAuthenticatedUsername();

        // Handle rejection
        if (RequestConstants.REJECTED.equals(requestStatus)) {
            if (log.isDebugEnabled()) {
                log.debug("Request {} is being rejected by user {}", id, username);
            }
            authorizeRequestAction(requestType);
            rejectRequest(id, username, request.getRemarks());
            return true;
        }

        if (log.isDebugEnabled()) {
            log.debug("Request {} is being approved by user {}", id, username);
        }
        
        // Handle approval
        authorizeRequestAction(requestType);
        boolean isRequestExecuted = executeRequestAction(id, requestType);

        if (isRequestExecuted) {
            approveRequest(id, username);
            return true;
        }

        return false;
    }

    /**
     * Get a pending request by its ID.
     *
     * @param id The ID of the request.
     * @return The pending request.
     * @throws AdminPortalClientException If the request is not found or is not pending.
     */
    private Request getPendingRequestById(String id) throws AdminPortalClientException {

        if (log.isDebugEnabled()) {
            log.debug("Checking for pending request with ID: {}", id);
        }

        return adminPortalDAO.getRequestById(id)
                .filter(request -> RequestConstants.PENDING.equals(request.getRequestStatus()))
                .orElseThrow(() -> new AdminPortalClientException(
                        ErrorMessage.ERROR_FAILED_TO_FETCH_REQUEST_DATA));
    }

    /**
     * Authorize the request action based on the request type.
     *
     * @param requestType The type of the request (e.g., organization deletion, tier update and user deletion).
     * @throws AdminPortalClientException If the user does not have the required authority.
     */
    private void authorizeRequestAction(String requestType) throws AdminPortalClientException {

        if (log.isDebugEnabled()) {
            log.debug("Checking authorization for request type: {}", requestType);
        }
        String requiredAuthority = switch (requestType) {
            case RequestTypes.ORGANIZATION_DELETION ->
                    scopesConfig.getPermissions().get("organization_delete_request").get("view");
            case RequestTypes.TIER_UPDATE -> scopesConfig.getPermissions().get("tier_update_request").get("view");
            case RequestTypes.USER_DELETION -> scopesConfig.getPermissions().get("user_delete_request").get("view");
            default -> null;
        };

        if (requiredAuthority == null || !SecurityUtil.hasAuthority(requiredAuthority)) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_AUTHORIZATION_DENIED);
        }

        if (log.isDebugEnabled()) {
            log.debug("Authorization successful for request type: {}", requestType);
        }
    }

    /**
     * Reject a request by its ID and set the approver's username and remarks.
     *
     * @param id       The ID of the request to reject.
     * @param username The username of the approver.
     * @param remarks  The remarks for the rejection.
     * @throws AdminPortalServerException If an error occurs while updating the request status.
     */
    private void rejectRequest(String id, String username, String remarks) throws AdminPortalServerException {

        adminPortalDAO.updateRequestStatus(id, RequestConstants.REJECTED);
        adminPortalDAO.setApprover(id, username);
        adminPortalDAO.addRemarks(id, username, remarks);
    }

    /**
     * Approve a request by its ID and set the approver's username.
     *
     * @param id       The ID of the request to approve.
     * @param username The username of the approver.
     * @throws AdminPortalServerException If an error occurs while updating the request status.
     */
    private void approveRequest(String id, String username) throws AdminPortalServerException {

        adminPortalDAO.updateRequestStatus(id, RequestConstants.APPROVED);
        adminPortalDAO.setApprover(id, username);
    }

    /**
     * Executes the action associated with the request type.
     *
     * @param id          The ID of the request.
     * @param requestType The type of the request (e.g., organization deletion, tier update and user deletion).
     * @return true if the action was executed successfully, false otherwise.
     * @throws AdminPortalException If an error occurs while executing the request action.
     */
    private boolean executeRequestAction(String id, String requestType) throws AdminPortalException {

        return switch (requestType) {
            case RequestTypes.ORGANIZATION_DELETION -> tenantService.deleteOrganization(id);
            case RequestTypes.TIER_UPDATE -> tenantService.updateOrganizationTier(id);
            case RequestTypes.USER_DELETION -> userService.deleteUser(id);
            default -> false;
        };
    }

    /**
     * Create a new request.
     *
     * @param subjectIdentifier The identifier of the subject for the request.
     * @param requestType       The type of the request.
     * @param requestProperties The properties of the request in JSON format.
     * @return true if the request was created successfully, false otherwise.
     * @throws AdminPortalClientException If a client error occurs while creating
     *                                    the request.
     */
    public boolean createRequest(String subjectIdentifier, String requestType, String requestProperties)
            throws AdminPortalException {

        if (log.isDebugEnabled()) {
            log.debug("Creating new request for subject identifer: {}", subjectIdentifier);
        }

        try {
            // check for existing requests
            List<Request> existingTenants = adminPortalDAO.getRequestByIdentifer(subjectIdentifier, requestType);

            if (!existingTenants.isEmpty()) {
                throw new AdminPortalClientException(ERROR_ORGANIZATION_DELETION_REQUEST_ALL_READY_EXISTS);
            }

            return adminPortalDAO.addRequest(SecurityUtil.getAuthenticatedUsername(),
                    requestType, subjectIdentifier, RequestConstants.PENDING, requestProperties) == 1;
        } catch (Exception e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_CREATE_REQUEST, e);
        }
    }

    /**
     * Delete a request by its ID.
     *
     * @param requestId The ID of the request to be deleted.
     * @return true if the request was deleted successfully, false otherwise.
     * @throws AdminPortalClientException If a client error occurs while deleting
     *                                    the request.
     */
    public boolean deleteRequestById(String requestId) throws AdminPortalException {

        if (log.isDebugEnabled()) {
            log.debug("Attempting to delete request with ID: {}", requestId);
        }
        
        validateRequestId(requestId);

        Request request = getRequestOrThrow(requestId);

        // Check if the request belongs to the authenticated user
        if (!request.getRequestUsername().equals(SecurityUtil.getAuthenticatedUsername())) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_CODE_USER_CANNOT_DELETE_REQUEST);
        }

        // Check if the request is already resolved (approved or rejected)
        if (isRequestResolved(request)) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_REQUEST_ALREADY_RESOLVED);
        }

        boolean deleted = adminPortalDAO.deleteRequestById(requestId);

        if (!deleted) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_DELETE_REQUEST);
        }

        return true;
    }

    /**
     * Validates that a request ID is not empty or blank.
     *
     * @param requestId The request ID to validate
     * @throws AdminPortalClientException If the request ID is empty or blank
     */
    private void validateRequestId(String requestId) throws AdminPortalClientException {

        if (StringUtils.isBlank(requestId)) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_REQUEST_BODY_IS_NULL);
        }
    }

    /**
     * Retrieves a request by ID or throws an exception if the request doesn't exist.
     *
     * @param requestId The ID of the request to retrieve
     * @return The Request object if found
     * @throws AdminPortalClientException If the request with the given ID does not exist
     */
    private Request getRequestOrThrow(String requestId) throws AdminPortalClientException {

        Optional<Request> requestDTO = adminPortalDAO.getRequestById(requestId);

        if (requestDTO.isEmpty()) {
            throw new AdminPortalClientException(ErrorMessage.ERROR_FAILED_TO_FETCH_REQUEST_DATA);
        }

        return requestDTO.get();
    }

    /**
     * Parses the JSON properties stored in a request into a JsonNode object.
     *
     * @param request The request containing JSON properties
     * @return A JsonNode representing the parsed properties
     * @throws JsonProcessingException If the JSON cannot be parsed
     */
    private JsonNode parseRequestProperties(Request request) throws JsonProcessingException {

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readTree(request.getRequestProperties());
    }

    /**
     * Populates basic information common to all request DTOs (ID, subject identifier, status, type).
     *
     * @param request  The source request containing the data
     * @param response The response DTO to populate with basic information
     */
    private void populateBasicRequestInfo(Request request, Object response) {

        if (response instanceof RequestDTO requestDTO) {
            requestDTO.setId(request.getRequestId().toString());
            requestDTO.setSubjectIdentifier(request.getRequestIdentifier());
            requestDTO.setRequestStatus(request.getRequestStatus());
            requestDTO.setRequestType(request.getRequestType());
        }
    }

    /**
     * Populates request metadata including requester name and request date.
     *
     * @param request  The source request containing the metadata
     * @param response The response DTO to populate with metadata
     */
    private void populateRequestMetadata(Request request, Object response) {

        if (response instanceof RequestDTO requestDTO) {
            requestDTO.setRequestedBy(request.getRequestUsername());
            requestDTO.setRequestedDate(CommonUtils.formatDateTime(request.getCreatedTime()));

            if (response instanceof TierUpdateRequestDTO tierUpdateRequestDTO) {
                tierUpdateRequestDTO.setOrganizationName(request.getRequestIdentifier());
            }
        }
    }

    /**
     * Populates information about request resolution (approval/rejection) including
     * approver name, remarks, and resolution date if applicable.
     *
     * @param requestId The ID of the request
     * @param request   The source request containing resolution data
     * @param response  The response DTO to populate with resolution information
     */
    private void populateRequestResolutionInfo(String requestId, Request request, Object response) {

        if (response instanceof RequestDTO requestDTO) {
            if (RequestConstants.APPROVED.equals(request.getRequestStatus())) {
                requestDTO.setResolvedBy(adminPortalDAO.getApprover(requestId));

                if (response instanceof OwnerDeletionRequestDTO ownerDeletionRequestDTO) {
                    ownerDeletionRequestDTO.setResolvedDate(CommonUtils.formatDateTime(request.getUpdatedTime()));
                }
            }

            if (RequestConstants.REJECTED.equals(request.getRequestStatus())) {
                requestDTO.setResolvedBy(adminPortalDAO.getApprover(requestId));

                switch (response) {
                    case TierUpdateRequestDTO tierUpdateRequestDTO ->
                            tierUpdateRequestDTO.setRemarks(adminPortalDAO.getRemarks(requestId));
                    case OrganizationDeletionRequestDTO organizationDeletionRequestDTO ->
                            organizationDeletionRequestDTO.setRemarks(adminPortalDAO.getRemarks(requestId));
                    case OwnerDeletionRequestDTO ownerDeletionRequestDTO -> ownerDeletionRequestDTO.setResolvedDate(
                            CommonUtils.formatDateTime(request.getUpdatedTime()));
                    default -> {
                    }
                }
            }
        }
    }

    /**
     * Populates Salesforce opportunity information for tier update requests if available.
     * This includes the Salesforce ID and opportunity name.
     * This is not mandatory and will be set to null if not found.
     *
     * @param jsonNode The JSON node containing Salesforce data
     * @param response The tier update response to populate with Salesforce information
     */
    private void populateSalesforceOpportunityInfo(JsonNode jsonNode, TierUpdateRequestDTO response) {

        JsonNode salesforceIdNode = jsonNode.get(SalesForceConstants.SALESFORCE_OPPORTUNITY_ID);
        if (!salesforceIdNode.isNull()) {
            String salesforceId = salesforceIdNode.asText();
            response.setSalesforceOpportunityId(salesforceId);
            try {
                response.setOpportunityName(salesForceService.getOpportunityNameById(salesforceId).orElse(null));
            } catch (AdminPortalException e) {
                // Log the exception but continue processing
                response.setOpportunityName(null);
            }
        }
    }

    /**
     * Populates tier and subscription details in tier update response DTOs.
     * This includes both current subscription details and requested changes.
     *
     * @param jsonNode The JSON node containing subscription parameters
     * @param request  The source request
     * @param response The tier update response to populate with subscription details
     * @throws AdminPortalServerException If subscription details cannot be retrieved
     */
    private void populateTierSubscriptionDetails(JsonNode jsonNode, Request request, TierUpdateRequestDTO response)
            throws AdminPortalServerException {

        JsonNode subscriptionDetailsNode = jsonNode.get(SUBSCRIPTION_DETAILS);
        if (!subscriptionDetailsNode.isNull()) {
            SubscriptionDetails requestedSubscriptionDetails = new SubscriptionDetails();
            requestedSubscriptionDetails.setMauCount(subscriptionDetailsNode.get(MAU_COUNT).asText());
            requestedSubscriptionDetails.setServiceProviderCount(
                    subscriptionDetailsNode.get(SERVICE_PROVIDER_COUNT).asText());
            requestedSubscriptionDetails.setIdpCount(subscriptionDetailsNode.get(IDP_COUNT).asText());
            requestedSubscriptionDetails.setSubOrgCount(
                    subscriptionDetailsNode.get(SUB_ORG_COUNT).asText());
            requestedSubscriptionDetails.setSupportLevel(
                    subscriptionDetailsNode.get(SUPPORT_LEVEL).asText());
            requestedSubscriptionDetails.setUsecase(jsonNode.get(USECASE).asText());

            response.setRequestSubscriptionDetails(requestedSubscriptionDetails);
        }

        SubscriptionDetails subscriptionDetails =
                subscriptionService.getSubscriptionTierMetaDataInfo(request.getRequestIdentifier());
        response.setSubscriptionDetails(subscriptionDetails);

        String currentTier = subscriptionService.getSubscriptionTierInfo(request.getRequestIdentifier()).getName();
        response.setCurrentTier(currentTier);

        JsonNode tierNode = jsonNode.get(TIER);
        if (!tierNode.isNull()) {
            response.setTier(tierNode.asText());
        }
    }

    /**
     * Populates owner information in responses that need it.
     *
     * @param organizationName The organization name to get owner info for
     * @param response         The response object to populate with owner information
     * @throws AdminPortalServerException If tenant details cannot be retrieved
     */
    private void populateOwnerInfo(String organizationName, Object response)
            throws AdminPortalServerException {

        try {
            Optional<TenantDetailsModel> tenantResponse =
                    tenantService.getTenantDetailsByTenantDomain(organizationName);

            if (tenantResponse.isPresent()) {
                String ownerName = tenantResponse.get().getOwner();

                if (response instanceof TierUpdateRequestDTO tierUpdateRequestDTO) {
                    tierUpdateRequestDTO.setOwnerName(ownerName);
                }
            }
        } catch (AdminPortalException e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_CODE_ERROR_GETTING_TENANT_INFO, e);
        }
    }

    /**
     * Populates organization information in organization deletion request responses.
     * This includes organization ID, domain, and owner information.
     *
     * @param organizationName The organization name to get information for
     * @param response         The organization deletion response to populate
     * @throws AdminPortalServerException If tenant details cannot be retrieved
     */
    private void populateOrganizationInfo(String organizationName, OrganizationDeletionRequestDTO response)
            throws AdminPortalServerException {

        try {
            Optional<TenantDetailsModel> tenantResponse =
                    tenantService.getTenantDetailsByTenantDomain(organizationName);

            if (tenantResponse.isPresent()) {
                TenantDetailsModel tenantDetails = tenantResponse.get();
                Organization tenant = new Organization(
                        tenantDetails.getId(),
                        tenantDetails.getOwner(),
                        tenantDetails.getDomain(),
                        MEMBER
                );

                response.setOrganizationForDeletion(tenant);
            }
        } catch (AdminPortalException e) {
            throw new AdminPortalServerException(ErrorMessage.ERROR_CODE_ERROR_GETTING_TENANT_INFO, e);
        }
    }

    /**
     * Checks if a request has been resolved (approved or rejected).
     *
     * @param request The request to check
     * @return true if the request has been approved or rejected, false otherwise
     */
    private boolean isRequestResolved(Request request) {

        return RequestConstants.APPROVED.equals(request.getRequestStatus()) ||
                RequestConstants.REJECTED.equals(request.getRequestStatus());
    }
}
