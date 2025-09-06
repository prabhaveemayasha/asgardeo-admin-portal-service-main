/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.response;

import com.asgardeo.admin.portal.backend.core.model.SubscriptionDetails;

/**
 * This class represents the response model for tier update request details.
 */
public class TierUpdateRequestDTO extends RequestDTO{

    private String remarks;

    private String organizationName;

    private String currentTier;

    private String tier;

    private String opportunityName;

    private String salesforceOpportunityId;

    private String ownerName;

    private SubscriptionDetails subscriptionDetails;

    private SubscriptionDetails requestSubscriptionDetails;

    public TierUpdateRequestDTO(String remarks, String organizationName, String currentTier, String tier,
                                String opportunityName, String salesforceOpportunityId, String ownerName, SubscriptionDetails subscriptionDetails,
                                SubscriptionDetails requestSubscriptionDetails) {

        this.remarks = remarks;
        this.organizationName = organizationName;
        this.currentTier = currentTier;
        this.tier = tier;
        this.opportunityName = opportunityName;
        this.salesforceOpportunityId = salesforceOpportunityId;
        this.ownerName = ownerName;
        this.subscriptionDetails = subscriptionDetails;
        this.requestSubscriptionDetails = requestSubscriptionDetails;
    }

    public TierUpdateRequestDTO(String id, String subjectIdentifier, String requestedBy,
                                String requestedDate,
                                String requestStatus, String requestType, String resolvedBy, String remarks,
                                String organizationName, String salesforceOpportunityId, String ownerName, String currentTier, String tier,
                                String opportunityName, SubscriptionDetails subscriptionDetails,
                                SubscriptionDetails requestSubscriptionDetails) {

        super(id, subjectIdentifier, requestedBy, requestedDate, requestStatus, requestType, resolvedBy);
        this.remarks = remarks;
        this.organizationName = organizationName;
        this.ownerName = ownerName;
        this.salesforceOpportunityId = salesforceOpportunityId;
        this.currentTier = currentTier;
        this.tier = tier;
        this.opportunityName = opportunityName;
        this.subscriptionDetails = subscriptionDetails;
        this.requestSubscriptionDetails = requestSubscriptionDetails;
    }

    public TierUpdateRequestDTO() {


    }

    public String getRemarks() {

        return remarks;
    }

    public void setRemarks(String remarks) {

        this.remarks = remarks;
    }

    public String getOrganizationName() {

        return organizationName;
    }

    public void setOrganizationName(String organizationName) {

        this.organizationName = organizationName;
    }

    public String getCurrentTier() {

        return currentTier;
    }

    public void setCurrentTier(String currentTier) {

        this.currentTier = currentTier;
    }

    public String getTier() {

        return tier;
    }

    public void setTier(String tier) {

        this.tier = tier;
    }

    public String getOpportunityName() {

        return opportunityName;
    }

    public void setOpportunityName(String opportunityName) {

        this.opportunityName = opportunityName;
    }

    public String getSalesforceOpportunityId() {

        return salesforceOpportunityId;
    }

    public void setSalesforceOpportunityId(String salesforceOpportunityId) {

        this.salesforceOpportunityId = salesforceOpportunityId;
    }

    public String getOwnerName() {

        return ownerName;
    }

    public void setOwnerName(String ownerName) {

        this.ownerName = ownerName;
    }

    public SubscriptionDetails getSubscriptionDetails() {

        return subscriptionDetails;
    }

    public void setSubscriptionDetails(SubscriptionDetails subscriptionDetails) {

        this.subscriptionDetails = subscriptionDetails;
    }

    public SubscriptionDetails getRequestSubscriptionDetails() {

        return requestSubscriptionDetails;
    }

    public void setRequestSubscriptionDetails(
            SubscriptionDetails requestSubscriptionDetails) {

        this.requestSubscriptionDetails = requestSubscriptionDetails;
    }
}
