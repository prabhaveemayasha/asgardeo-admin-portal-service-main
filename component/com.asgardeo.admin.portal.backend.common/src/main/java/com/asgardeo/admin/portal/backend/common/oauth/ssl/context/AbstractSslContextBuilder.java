/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.common.oauth.ssl.context;

import com.asgardeo.admin.portal.backend.common.exception.AdminPortalClientException;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalServerException;
import com.asgardeo.admin.portal.backend.common.oauth.IntrospectionHandler;
import com.asgardeo.admin.portal.backend.common.oauth.ssl.TrustAnyTrustManager;
import com.asgardeo.admin.portal.backend.common.secret.Secrets;
import jakarta.annotation.PostConstruct;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;

import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_CODE_ERROR_CREATING_SSL_SOCKET_CONTEXT;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_CODE_KEYSTORE_LOCATION_NOT_CONFIGURED;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_CODE_KEYSTORE_PASSWORD_IS_NULL;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_CODE_KEYSTORE_TYPE_NOT_CONFIGURED;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_CODE_TRUSTSTORE_NOT_CONFIGURED;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_GETTING_KEY_MANAGER_FILES;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_GETTING_TRUST_MANAGER_FILES;

/**
 * Class for building SSL context.
 */
@Configuration
public class AbstractSslContextBuilder {

    private static final Logger LOG = LogManager.getLogger(AbstractSslContextBuilder.class);

    @Autowired
    protected Secrets secrets;

    @Value("${http.client.ssl.trust-store-location}")
    protected Resource trustStore;

    @Value("${http.client.ssl.trust-any-cert:false}")
    protected boolean trustAnyCert;

    @Value("${server.ssl.key-store:#{null}}")
    protected Resource keyStore;

    @Value("${server.ssl.key-store-type:#{null}}")
    protected String keyStoreType;

    protected char[] keyStorePassword;

    protected char[] trustStorePassword;

    @PostConstruct
    private void init() {

        keyStorePassword = secrets.getKeystorePassword().toCharArray();
        trustStorePassword = secrets.getTruststorePassword().toCharArray();
    }

    /**
     * Bean to get SSL Context.
     *
     * @return SSLContext.
     * @throws AdminPortalClientException If error occurred while creating the bean.
     */
    @Bean
    @Primary
    public SSLContext sslContext() throws AdminPortalClientException {

        if (trustAnyCert) {
            try {
                SSLContext ctx = SSLContext.getInstance("TLS");
                ctx.init(null, new TrustManager[]{new TrustAnyTrustManager()}, null);
                return ctx;
            } catch (NoSuchAlgorithmException | KeyManagementException e) {
                throw new AdminPortalClientException(ERROR_CODE_ERROR_CREATING_SSL_SOCKET_CONTEXT.getMessage(),
                        ERROR_CODE_ERROR_CREATING_SSL_SOCKET_CONTEXT.getCode());
            }
        }

        SSLContext sslContext;
        try {
            KeyStore keystore = KeyStore.getInstance(keyStoreType);
            keystore.load(keyStore.getInputStream(), keyStorePassword);

            sslContext = SSLContextBuilder.create().loadTrustMaterial(trustStore.getFile(), trustStorePassword)
                    .loadKeyMaterial(keystore, keyStorePassword).build();
        } catch (NoSuchAlgorithmException | KeyStoreException | CertificateException | KeyManagementException |
                 IOException | UnrecoverableKeyException e) {
            LOG.error("err:" + e.toString());
            throw new AdminPortalClientException(ERROR_CODE_ERROR_CREATING_SSL_SOCKET_CONTEXT.getMessage(),
                    ERROR_CODE_ERROR_CREATING_SSL_SOCKET_CONTEXT.getCode());

        }
        return sslContext;
    }

    /**
     * Bean to get key managers for RPC channel initiation.
     *
     * @return KeyManagers to initiate RPC channels.
     * @throws AdminPortalServerException Error on creating the bean.
     */
    @Bean
    @Qualifier("KeyManagersForRPCChannels")
    public KeyManager[] getKeyManagers() throws AdminPortalServerException {

        try {
            if (keyStore == null) {
                throw new AdminPortalServerException(ERROR_CODE_KEYSTORE_LOCATION_NOT_CONFIGURED.getMessage(),
                        ERROR_CODE_KEYSTORE_LOCATION_NOT_CONFIGURED.getCode());
            }

            if (keyStoreType == null) {
                throw new AdminPortalServerException(ERROR_CODE_KEYSTORE_TYPE_NOT_CONFIGURED.getMessage(),
                        ERROR_CODE_KEYSTORE_TYPE_NOT_CONFIGURED.getCode());
            }

            if (keyStorePassword == null) {
                throw new AdminPortalServerException(ERROR_CODE_KEYSTORE_PASSWORD_IS_NULL.getMessage(),
                        ERROR_CODE_KEYSTORE_PASSWORD_IS_NULL.getCode());
            }
            KeyStore keystore = KeyStore.getInstance(keyStoreType);
            keystore.load(this.keyStore.getInputStream(), keyStorePassword);
            KeyManagerFactory keyManagerFactory =
                    KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            keyManagerFactory.init(keystore, keyStorePassword);
            return keyManagerFactory.getKeyManagers();
        } catch (UnrecoverableKeyException | CertificateException | KeyStoreException | IOException |
                 NoSuchAlgorithmException e) {
            throw new AdminPortalServerException(ERROR_GETTING_KEY_MANAGER_FILES.getMessage(),
                    ERROR_GETTING_KEY_MANAGER_FILES.getCode(), e);
        }
    }

    /**
     * Bean to get trust managers for RPC channel initiation.
     *
     * @return TrustManagers to initiate RPC channels.
     * @throws AdminPortalServerException Error on creating the bean.
     */
    @Bean
    @Qualifier("TrustManagersForRPCChannels")
    public TrustManager[] getTrustManagers() throws AdminPortalServerException {

        try {
            if (trustStore == null || trustStorePassword == null) {
                throw new AdminPortalServerException(ERROR_CODE_TRUSTSTORE_NOT_CONFIGURED.getMessage(),
                        ERROR_CODE_TRUSTSTORE_NOT_CONFIGURED.getCode());
            }
            KeyStore truststore = KeyStore.getInstance(KeyStore.getDefaultType());
            truststore.load(trustStore.getInputStream(), trustStorePassword);
            TrustManagerFactory trustManagerFactory =
                    TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(truststore);
            return trustManagerFactory.getTrustManagers();
        } catch (CertificateException | NoSuchAlgorithmException | IOException | KeyStoreException e) {
            throw new AdminPortalServerException(ERROR_GETTING_TRUST_MANAGER_FILES.getCode(),
                    ERROR_GETTING_TRUST_MANAGER_FILES.getMessage(), e);
        }
    }
}
