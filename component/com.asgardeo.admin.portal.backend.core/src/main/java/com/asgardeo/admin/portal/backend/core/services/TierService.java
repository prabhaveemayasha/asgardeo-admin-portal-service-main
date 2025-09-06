/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.services;

import com.asgardeo.admin.portal.backend.common.constants.ErrorMessage;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalClientException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalServerException;
import com.asgardeo.admin.portal.backend.core.constants.RequestConstants;
import com.asgardeo.admin.portal.backend.core.dao.AdminPortalDAO;
import com.asgardeo.admin.portal.backend.core.model.SubscriptionDetails;
import com.asgardeo.admin.portal.backend.core.model.TiersList;
import com.asgardeo.admin.portal.backend.core.model.requests.RequestCreationDTO;
import com.asgardeo.admin.portal.backend.core.services.subscription.SubscriptionService;
import com.asgardeo.admin.portal.backend.core.utils.SecurityUtil;
import com.wso2.identity.asgardeo.subscriptions.service.rpc.subscriptions.Tier;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.SSLContext;

import static com.asgardeo.admin.portal.backend.common.constants.RequestTypes.TIER_UPDATE;

/**
 * Service class for handling tier related operations.
 */
@Service
public class TierService {

    private static final Logger log = LogManager.getLogger(TierService.class);

    private SSLContext sslContext;

    private final SubscriptionService subscriptionService;

    private final TenantService tenantService;

    public TierService(SubscriptionService subscriptionService, TenantService tenantService,
                       AdminPortalDAO adminPortalDAO) {

        this.subscriptionService = subscriptionService;
        this.tenantService = tenantService;
        this.adminPortalDAO = adminPortalDAO;
    }

    @Autowired
    public void setSslContext(SSLContext sslContext) {

        this.sslContext = sslContext;
    }

    private final AdminPortalDAO adminPortalDAO;

    /**
     * Get the list of tiers available in the system.
     *
     * @return A list of TiersList objects containing tier details.
     */
    public List<TiersList> getTiers() {
        log.debug("Retrieving all available tiers");
        List<TiersList> tierDetails = new ArrayList<>();
        List<Tier> tiers = subscriptionService.getTiers().getTierListList();
        log.debug("Found {} tiers", tiers.size());

        for (Tier tier : tiers) {
            SubscriptionDetails subscriptionDetails = new SubscriptionDetails();

            // get subscription details
            tier.getSubscriptionMetadataList().forEach(subscription -> {
                switch (subscription.getAttributeName()) {
                    case "use_case" -> subscriptionDetails.setUsecase(subscription.getAttributeValue());
                    case "mau_quota" -> subscriptionDetails.setMauCount(subscription.getAttributeValue());
                    case "sp_quota" -> subscriptionDetails.setServiceProviderCount(subscription.getAttributeValue());
                    case "idp_quota" -> subscriptionDetails.setIdpCount(subscription.getAttributeValue());
                    case "sub_org_quota" -> subscriptionDetails.setSubOrgCount(subscription.getAttributeValue());
                    case "support_level" -> subscriptionDetails.setSupportLevel(subscription.getAttributeValue());
                }
            });

            tierDetails.add(new TiersList(
                    tier.getUuid(),
                    tier.getName(),
                    tier.getDescription(),
                    subscriptionDetails));
                    
            if (log.isDebugEnabled()) {
                log.debug("Added tier details for: {}", tier.getName());
            }
        }
        return tierDetails;
    }
}
