/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.common.secret;

/**
 * Configs from secrets manager.
 */
public class Secrets {

    private String truststorePassword;
    private String keystorePassword;
    private String keyPassword;
    private String clientSecretFromConfigFile;
    private String salesforceClientIdFromConfigFile;
    private String salesforceClientSecretFromConfigFile;
    private String databaseUsername;
    private String databasePassword;
    private String tenantDeletionUserPassword;
    private String tenantDeletionAppSecret;
    private String scimPassword;
    private String tenantDeletionUserUsername;
    private String userDeletionUserUsername;

    public String getTenantDeletionUserUsername() {

        return tenantDeletionUserUsername;
    }

    public void setTenantDeletionUserUsername(String tenantDeletionUserUsername) {

        this.tenantDeletionUserUsername = tenantDeletionUserUsername;
    }

    public String getUserDeletionUserUsername() {

        return userDeletionUserUsername;
    }

    public void setUserDeletionUserUsername(String userDeletionUserUsername) {

        this.userDeletionUserUsername = userDeletionUserUsername;
    }

    public String getTruststorePassword() {

        return truststorePassword;
    }

    public void setTruststorePassword(String truststorePassword) {

        this.truststorePassword = truststorePassword;
    }

    public String getKeystorePassword() {

        return keystorePassword;
    }

    public void setKeystorePassword(String keystorePassword) {

        this.keystorePassword = keystorePassword;
    }

    public String getKeyPassword() {

        return keyPassword;
    }

    public void setKeyPassword(String keyPassword) {

        this.keyPassword = keyPassword;
    }

    public String getClientSecretFromConfigFile() {

        return clientSecretFromConfigFile;
    }

    public void setClientSecretFromConfigFile(String clientSecretFromConfigFile) {

        this.clientSecretFromConfigFile = clientSecretFromConfigFile;
    }

    public String getSalesforceClientSecretFromConfigFile() {

        return salesforceClientSecretFromConfigFile;
    }

    public void setSalesforceClientSecretFromConfigFile(String salesforceClientSecretFromConfigFile) {

        this.salesforceClientSecretFromConfigFile = salesforceClientSecretFromConfigFile;
    }

    public String getSalesforceClientIdFromConfigFile() {

        return salesforceClientIdFromConfigFile;
    }

    public void setSalesforceClientIdFromConfigFile(String salesforceClientIdFromConfigFile) {

        this.salesforceClientIdFromConfigFile = salesforceClientIdFromConfigFile;
    }

    public String getDatabaseUsername() {

        return databaseUsername;
    }

    public void setDatabaseUsername(String databaseUsername) {

        this.databaseUsername = databaseUsername;
    }

    public String getDatabasePassword() {

        return databasePassword;
    }

    public void setDatabasePassword(String databasePassword) {

        this.databasePassword = databasePassword;
    }

    public String getTenantDeletionUserPassword() {

        return tenantDeletionUserPassword;
    }

    public void setTenantDeletionUserPassword(String tenantDeletionUserPassword) {

        this.tenantDeletionUserPassword = tenantDeletionUserPassword;
    }

    public String getTenantDeletionAppSecret() {

        return tenantDeletionAppSecret;
    }

    public void setTenantDeletionAppSecret(String tenantDeletionAppSecret) {

        this.tenantDeletionAppSecret = tenantDeletionAppSecret;
    }

    public String getUserDeletionUserPassword() {

        return scimPassword;
    }

    public void setScimPassword(String scimPassword) {

        this.scimPassword = scimPassword;
    }
}
