/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.common;

import com.asgardeo.admin.portal.backend.common.exception.OAuthClientException;
import com.asgardeo.admin.portal.backend.common.oauth.IntrospectionHandler;
import com.asgardeo.admin.portal.backend.common.config.OAuthConfig;
import com.asgardeo.admin.portal.backend.common.secret.Secrets;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

import javax.net.ssl.SSLContext;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Test class for IntrospectionHandler.
 */
@ExtendWith(MockitoExtension.class)
class IntrospectionHandlerTest {

    @Mock
    private OAuthConfig mockOAuthConfig;

    @Mock
    private Secrets secrets;

    private SSLContext sslContext;

    private IntrospectionHandler introspectionHandler;

    private final String dummyIntrospectionEndpoint = "http://www.example.com";

    private final String invalidUrl = "invalidUrl";

    private String dummyToken = "dummyToken";

    private final String invalidToken = null;

    @BeforeEach
    void setUp() throws KeyManagementException, NoSuchAlgorithmException {

        MockitoAnnotations.openMocks(this);
        sslContext = Mockito.mock(SSLContext.class);
        sslContext = SSLContext.getInstance("TLS");
        sslContext.init(null, null, new SecureRandom());
        introspectionHandler =
                new IntrospectionHandler(mockOAuthConfig.getIntrospectionEndpoint(), mockOAuthConfig, secrets, new RestTemplate()
                );

        //make a dummy token

    }

    @Test
    void invalidOauthConfigTest() {

        IntrospectionHandler introspectionHandler =
                new IntrospectionHandler(null, mockOAuthConfig, secrets, new RestTemplate());
        assertThrows(OAuthClientException.class, () -> introspectionHandler.introspect(dummyToken));
    }

    @Test
    void invalidTokenTest() {

        IntrospectionHandler introspectionHandler =
                new IntrospectionHandler(mockOAuthConfig.getIntrospectionEndpoint(), mockOAuthConfig, secrets, new RestTemplate()
                );
        assertThrows(OAuthClientException.class, () -> introspectionHandler.introspect(invalidToken));
    }

    @Test
    void invalidURLTest() {

        IntrospectionHandler introspectionHandler =
                new IntrospectionHandler(invalidUrl, mockOAuthConfig, secrets, new RestTemplate());
        assertThrows(OAuthClientException.class, () -> introspectionHandler.introspect(dummyToken));
    }

    @Test
    void missingOAuthConfigThrowsOAuthException() {

        introspectionHandler =
                new IntrospectionHandler(dummyIntrospectionEndpoint, null, secrets, new RestTemplate());

        OAuthClientException
                exception = assertThrows(OAuthClientException.class, () -> introspectionHandler.introspect(dummyToken));
        assertEquals("OAuth configuration not provided", exception.getMessage());
    }
}
