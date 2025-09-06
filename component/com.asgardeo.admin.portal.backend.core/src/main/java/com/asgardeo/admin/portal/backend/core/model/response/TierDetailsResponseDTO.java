/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.response;

import com.asgardeo.admin.portal.backend.core.model.SubscriptionDetails;

import java.util.List;

/**
 * This class represents the response model for tier details.
 */
public class TierDetailsResponseDTO {

    private String tierId;

    private String tier;

    private String ownerName;

    private String organizationName;

    private String associationType;

    private String useCase;

    public TierDetailsResponseDTO(String tierId, String tier, String ownerName, String organizationName,
                               String associationType, String useCase) {

        this.tierId = tierId;
        this.tier = tier;
        this.ownerName = ownerName;
        this.organizationName = organizationName;
        this.associationType = associationType;
        this.useCase = useCase;
    }

    public String getTierId() {

        return tierId;
    }

    public void setTierId(String tierId) {

        this.tierId = tierId;
    }

    public String getTier() {

        return tier;
    }

    public void setTier(String tier) {

        this.tier = tier;
    }

    public String getOwnerName() {

        return ownerName;
    }

    public void setOwnerName(String ownerName) {

        this.ownerName = ownerName;
    }

    public String getOrganizationName() {

        return organizationName;
    }

    public void setOrganizationName(String organizationName) {

        this.organizationName = organizationName;
    }

    public String getAssociationType() {

        return associationType;
    }

    public void setAssociationType(String associationType) {

        this.associationType = associationType;
    }

    public String getUseCase() {

        return useCase;
    }

    public void setUseCase(String useCase) {

        this.useCase = useCase;
    }

}
