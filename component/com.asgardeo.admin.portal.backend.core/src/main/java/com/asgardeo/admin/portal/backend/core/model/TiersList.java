/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model;

/**
 * This class represents a tier in the system.
 */
public class TiersList {
    private String tierId;
    private String tierName;
    private String tierDescription;
    private SubscriptionDetails subscriptionDetails;


    public TiersList() {
    }

    public TiersList(String tierId, String tierName, String tierDescription, SubscriptionDetails subscriptionDetails) {
        this.tierId = tierId;
        this.tierName = tierName;
        this.tierDescription = tierDescription;
        this.subscriptionDetails = subscriptionDetails;
    }

    public String getTierId() {
        return tierId;
    }

    public void setTierId(String tierId) {
        this.tierId = tierId;
    }

    public String getTierName() {
        return tierName;
    }

    public void setTierName(String tierName) {
        this.tierName = tierName;
    }

    public String getTierDescription() {
        return tierDescription;
    }

    public void setTierDescription(String tierDescription) {
        this.tierDescription = tierDescription;
    }

    public SubscriptionDetails getSubscriptionDetails() {
        return subscriptionDetails;
    }

    public void setSubscriptionDetails(SubscriptionDetails subscriptionDetails) {
        this.subscriptionDetails = subscriptionDetails;
    }


}
