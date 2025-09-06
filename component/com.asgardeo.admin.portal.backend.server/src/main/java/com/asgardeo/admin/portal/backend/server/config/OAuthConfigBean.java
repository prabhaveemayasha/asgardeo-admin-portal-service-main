/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.server.config;

import com.asgardeo.admin.portal.backend.common.config.OAuthConfig;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuration bean for OAuth.
 */
@Configuration
@ConfigurationProperties(prefix = "admin-portal.oauth")
public class OAuthConfigBean implements OAuthConfig {

    private String introspectionEndpoint;
    private String clientId;
    private String clientSecret;
    private String clientSecretFilePath;
    private String trustStorePath;
    private String trustStorePassword;
    private String trustStorePasswordFilePath;
    private boolean ignoreCertificateValidation;

    private List<String> allowedScopes;

    public String getIntrospectionEndpoint() {

        return introspectionEndpoint;
    }

    public void setIntrospectionEndpoint(String introspectionEndpoint) {

        this.introspectionEndpoint = introspectionEndpoint;
    }

    public String getClientId() {

        return clientId;
    }

    public void setClientId(String clientId) {

        this.clientId = clientId;
    }

    public String getClientSecret() {

        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {

        this.clientSecret = clientSecret;
    }

    public String getClientSecretFilePath() {

        return clientSecretFilePath;
    }

    public void setClientSecretFilePath(String clientSecretFilePath) {

        this.clientSecretFilePath = clientSecretFilePath;
    }

    public String getTrustStorePath() {

        return trustStorePath;
    }

    public void setTrustStorePath(String trustStorePath) {

        this.trustStorePath = trustStorePath;
    }

    public String getTrustStorePassword() {

        return trustStorePassword;
    }

    public void setTrustStorePassword(String trustStorePassword) {

        this.trustStorePassword = trustStorePassword;
    }

    public String getTrustStorePasswordFilePath() {

        return trustStorePasswordFilePath;
    }

    public void setTrustStorePasswordFilePath(String trustStorePasswordFilePath) {

        this.trustStorePasswordFilePath = trustStorePasswordFilePath;
    }

    public boolean isIgnoreCertificateValidation() {

        return ignoreCertificateValidation;
    }

    public void setIgnoreCertificateValidation(boolean ignoreCertificateValidation) {

        this.ignoreCertificateValidation = ignoreCertificateValidation;
    }

    public List<String> getAllowedScopes() {

        return allowedScopes;
    }

    public void setAllowedScopes(List<String> allowedScopes) {

        this.allowedScopes = allowedScopes;
    }
}
