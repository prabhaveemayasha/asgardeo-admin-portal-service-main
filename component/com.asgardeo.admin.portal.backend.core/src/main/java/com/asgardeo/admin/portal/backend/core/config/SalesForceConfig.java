/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.config;

import com.asgardeo.admin.portal.backend.common.secret.Secrets;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class for Salesforce integration.
 * This class holds the configuration properties required for connecting to Salesforce.
 */
@Configuration
@ConfigurationProperties(prefix = "salesforce")
public class SalesForceConfig {

    private String tokenUrl;
    private String grantType;
    private String queryUrl;
    private String instanceUrl;
    
    private Secrets secrets;
    
    /**
     * Sets the secrets from the Secrets Manager.
     *
     * @param secrets Secrets from the Secrets Manager.
     */
    @Autowired
    public void setSecrets(Secrets secrets) {
        this.secrets = secrets;
    }

    public String getClientId() {
        return secrets.getSalesforceClientIdFromConfigFile();
    }

    public String getClientSecret() {
        return secrets.getSalesforceClientSecretFromConfigFile();
    }

    public String getTokenUrl() {
        return tokenUrl;
    }

    public void setTokenUrl(String tokenUrl) {
        this.tokenUrl = tokenUrl;
    }

    public String getGrantType() {
        return grantType;
    }

    public void setGrantType(String grantType) {
        this.grantType = grantType;
    }
    
    public String getQueryUrl() {
        return queryUrl;
    }
    
    public void setQueryUrl(String queryUrl) {
        this.queryUrl = queryUrl;
    }

    public String getInstanceUrl() {
        return instanceUrl;
    }

    public void setInstanceUrl(String instanceUrl) {
        this.instanceUrl = instanceUrl;
    }
}
