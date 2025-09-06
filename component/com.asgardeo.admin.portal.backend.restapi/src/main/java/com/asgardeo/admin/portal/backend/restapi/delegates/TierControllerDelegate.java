/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.restapi.delegates;

import com.asgardeo.admin.portal.backend.core.model.TiersList;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * Interface for handling tier-related operations. use to work with the Subscription service.
 */
public interface TierControllerDelegate {

    /**
     * Get the list of tiers available in the Subscription service.
     *
     * @return A list of TiersList objects containing tier details.
     */
    ResponseEntity<List<TiersList>> getTiers();
}
