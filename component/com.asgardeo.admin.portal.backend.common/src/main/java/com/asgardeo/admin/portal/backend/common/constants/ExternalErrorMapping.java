/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.common.constants;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * This class provides a mapping from external system error codes to internal AAP error codes.
 * For example, mapping TM-1001 (from an external system) to AAP_1102 (internal error code).
 */
public class ExternalErrorMapping {

    // Tenant Management service error mappings (TM prefix)
    private static final Map<String, String> TENANT_MANAGEMENT_ERROR_MAP = createTenantManagementErrorMap();
    
    // Master map containing all mappings
    private static final Map<String, String> MASTER_ERROR_MAP = createMasterErrorMap();

    /**
     * Gets the internal AAP error code for the corresponding external error code.
     *
     * @param externalErrorCode The external error code (e.g., "TM-1001")
     * @return The corresponding internal AAP error code (e.g., "AAP_1102") or null if no mapping exists
     */
    public static String getInternalErrorCode(String externalErrorCode) {
        return MASTER_ERROR_MAP.get(externalErrorCode);
    }

    /**
     * Gets the ErrorMessage enum constant for the corresponding external error code.
     *
     * @param externalErrorCode The external error code (e.g., "TM-1001")
     * @return The corresponding ErrorMessage enum or null if no mapping exists
     */
    public static ErrorMessage getErrorMessageForExternalCode(String externalErrorCode) {
        String internalCode = MASTER_ERROR_MAP.get(externalErrorCode);
        if (internalCode == null) {
            return null;
        }

        // Search for matching error message by code
        for (ErrorMessage errorMessage : ErrorMessage.values()) {
            if (errorMessage.getCode().equals(internalCode)) {
                return errorMessage;
            }
        }
        
        return null;
    }

    // Create the Tenant Management error mappings
    private static Map<String, String> createTenantManagementErrorMap() {
        Map<String, String> map = new HashMap<>();
        
        // Add mappings (External error code -> Internal error code)
        map.put("TM-10001", ErrorMessage.ERROR_CODE_NO_USER_FOUND.getCode());
        
        return Collections.unmodifiableMap(map);
    }


    // Create the master map containing all mappings
    private static Map<String, String> createMasterErrorMap() {
        Map<String, String> masterMap = new HashMap<>();
        
        // Add all service-specific maps to the master map
        masterMap.putAll(TENANT_MANAGEMENT_ERROR_MAP);
        
        return Collections.unmodifiableMap(masterMap);
    }
}
