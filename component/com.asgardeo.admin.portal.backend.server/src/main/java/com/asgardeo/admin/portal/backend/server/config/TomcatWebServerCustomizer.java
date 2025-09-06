/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.server.config;

import com.asgardeo.admin.portal.backend.common.secret.Secrets;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.Ssl;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.stereotype.Component;

/**
 * secret provider for tomcat.
 */
@Component
public class TomcatWebServerCustomizer implements WebServerFactoryCustomizer<TomcatServletWebServerFactory> {

    String keystorePassword;
    String keyPassword;
    String truststorePassword;

    /**
     * Setting secrets for TomcatServletWebServerFactory.
     *
     * @param secrets Secrets from secrets manager.
     */
    @Autowired
    public void setSecrets(Secrets secrets) {

        keyPassword = secrets.getKeyPassword();
        keystorePassword = secrets.getKeystorePassword();
        truststorePassword = secrets.getTruststorePassword();
    }

    @Override
    public void customize(TomcatServletWebServerFactory factory) {

        Ssl ssl = factory.getSsl();
        if (ssl != null && ssl.isEnabled()) {
            ssl.setKeyPassword(keyPassword);
            ssl.setKeyStorePassword(keystorePassword);
            ssl.setTrustStorePassword(truststorePassword);
            factory.setSsl(ssl);
        }
    }
}
