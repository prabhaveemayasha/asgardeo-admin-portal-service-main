/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.common.secret;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.io.FileUtils;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalClientException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_CANNOT_GET_SECRET;

/**
 * Secret manager implementation.
 */
@Configuration
public class SecretManager {

    private static final Logger log = LogManager.getLogger(SecretManager.class);

    @Value("${config.file-directory}")
    private String configFilesLocation;

    @Value("${config.file-name.client-secret}")
    private String clientSecretConfigFile;

    @Value("${config.file-name.keystore-password}")
    private String keystorePasswordConfigFile;

    @Value("${config.file-name.truststore-password}")
    private String trustStorePasswordConfigFile;

    @Value("${config.file-name.salesforce-client-id}")
    private String salesforceClientIdConfigFile;

    @Value("${config.file-name.salesforce-client-secret}")
    private String salesforceClientSecretConfigFile;

    @Value("${config.file-name.database-username}")
    private String databaseUsernameConfigFile;

    @Value("${config.file-name.database-password}")
    private String databasePasswordConfigFile;

    @Value("${config.file-name.tenant-deletion-user-password}")
    private String tenantDeletionUserPasswordConfigFile;

    @Value("${config.file-name.tenant-deletion-password}")
    private String tenantDeletionPasswordConfigFile;

    @Value("${config.file-name.scim-password}")
    private String scimPasswordConfigFile;

    @Value("${config.file-name.tenant-deletion-user-username}")
    private String tenantDeletionUserUsernameConfigFile;

    @Value("${config.file-name.user-deletion-user-username}")
    private String userDeletionUserUsernameConfigFile;

    /**
     * Get secrets.
     *
     * @return {@link Secrets} secrets.
     * @throws AdminPortalClientException If an error occurred while getting the secrets.
     */
    @Bean
    public Secrets getSecret() throws AdminPortalClientException {

        log.info("Secret information will be retrieved from configuration files");

        try {
            Secrets secrets = new Secrets();
            secrets.setClientSecretFromConfigFile(getConfigFromFile(clientSecretConfigFile));
            secrets.setKeystorePassword(getConfigFromFile(keystorePasswordConfigFile));
            secrets.setTruststorePassword(getConfigFromFile(trustStorePasswordConfigFile));
            secrets.setSalesforceClientSecretFromConfigFile(getConfigFromFile(salesforceClientSecretConfigFile));
            secrets.setSalesforceClientIdFromConfigFile(getConfigFromFile(salesforceClientIdConfigFile));
            secrets.setDatabaseUsername(getConfigFromFile(databaseUsernameConfigFile));
            secrets.setDatabasePassword(getConfigFromFile(databasePasswordConfigFile));
            secrets.setTenantDeletionUserPassword(getConfigFromFile(tenantDeletionUserPasswordConfigFile));
            secrets.setTenantDeletionAppSecret(getConfigFromFile(tenantDeletionPasswordConfigFile));
            secrets.setScimPassword(getConfigFromFile(scimPasswordConfigFile));
            secrets.setTenantDeletionUserUsername(getConfigFromFile(tenantDeletionUserUsernameConfigFile));
            secrets.setUserDeletionUserUsername(getConfigFromFile(userDeletionUserUsernameConfigFile));
            return secrets;

        } catch (Exception e) {
            throw new AdminPortalClientException(ERROR_CANNOT_GET_SECRET);
        }

    }

    /**
     * Read configuration from a given file.
     *
     * @param filePath File path from the home root.
     * @return Configuration in the given file.
     */
    private String getConfigFromFile(String filePath) {

        if (StringUtils.isEmpty(filePath)) {
            return null;
        }
        String value = null;
        try {
            File file = new File(configFilesLocation + "/" + filePath);
            value = FileUtils.readFileToString(file, StandardCharsets.UTF_8.name());
        } catch (IOException e) {
            log.error("Failed to load configurations from the file: " + filePath);
        }
        return value;
    }
}
