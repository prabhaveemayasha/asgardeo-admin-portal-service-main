/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.common.oauth;

import com.asgardeo.admin.portal.backend.common.config.OAuthConfig;
import com.asgardeo.admin.portal.backend.common.exception.OAuthClientException;
import com.asgardeo.admin.portal.backend.common.model.IntrospectionResponse;
import com.asgardeo.admin.portal.backend.common.secret.Secrets;
import com.asgardeo.admin.portal.backend.common.utils.APIUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static com.asgardeo.admin.portal.backend.common.constants.CommonConstants.ACTIVE;
import static com.asgardeo.admin.portal.backend.common.constants.CommonConstants.CORRELATION_HEADER;
import static com.asgardeo.admin.portal.backend.common.constants.CommonConstants.ORG_ID;
import static com.asgardeo.admin.portal.backend.common.constants.CommonConstants.SCOPE;
import static com.asgardeo.admin.portal.backend.common.constants.CommonConstants.USERNAME_ATTRIBUTE_KEY;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_AUTHENTICATING_INTROSPECTION_ENDPOINT;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_CLIENT_SECRET_NOT_PROVIDED;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_INTROSPECTION_NOT_PROVIDED;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_INTROSPECTION_RESPONSE_IS_NULL;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_INTROSPECTION_TOKEN_NOT_PROVIDED;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_NON_EXISTING_TENANT_DOMAIN;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_OAUTH_CONFIG_NOT_PROVIDED;
import static com.asgardeo.admin.portal.backend.common.constants.ErrorMessage.ERROR_VALIDATING_ACCESS_TOKEN;

/**
 * OAuth 2.0 Introspection Handler
 * This class is used to introspect the give access token against the give OAuth provider.
 *
 * @version 1.0.0
 * @since 1.0.0
 */
public class IntrospectionHandler {

    private static final Logger LOG = LogManager.getLogger(IntrospectionHandler.class);

    private final OAuthConfig oAuthConfig;
    private final String introspectionEndpoint;
    private final Secrets secrets;
    private final RestTemplate restTemplate;

    /**
     * Constructor of IntrospectionHandler.
     *
     * @param oAuthConfig           OAuth 2.0 configurations related introspection.
     * @param introspectionEndpoint Introspection endpoint of the OAuth provider.
     */
    public IntrospectionHandler(String introspectionEndpoint, OAuthConfig oAuthConfig, Secrets secrets,
                                RestTemplate restTemplate) {

        this.oAuthConfig = oAuthConfig;
        this.introspectionEndpoint = introspectionEndpoint;
        this.secrets = secrets;
        this.restTemplate = restTemplate;
    }

    /**
     * Introspect the given access token against the OAuth provider.
     *
     * @param token Access token to be introspected.
     * @return Introspection response.
     * @throws OAuthClientException If an error occurs while introspecting the token.
     */
    public IntrospectionResponse introspect(String token) throws OAuthClientException {

        if (oAuthConfig == null) {
            throw new OAuthClientException(ERROR_OAUTH_CONFIG_NOT_PROVIDED);
        }

        if (StringUtils.isBlank(introspectionEndpoint)) {
            throw new OAuthClientException(ERROR_INTROSPECTION_NOT_PROVIDED);
        }

        if (StringUtils.isBlank(token)) {
            throw new OAuthClientException(ERROR_INTROSPECTION_TOKEN_NOT_PROVIDED);
        }


        String clientSecret = oAuthConfig.getClientSecret();
        if (StringUtils.isBlank(clientSecret)) {
            if (LOG.isDebugEnabled()) {
                LOG.debug("Client secret is not provided. Trying to read it from the file.");
            }

            // If the client secret is not provided in the configuration, then read it from the file.
            clientSecret = secrets.getClientSecretFromConfigFile();
        }

        if (StringUtils.isBlank(clientSecret)) {
            throw new OAuthClientException(ERROR_CLIENT_SECRET_NOT_PROVIDED);
        }

        // Base64 encode the client id and client secret (RFC 6749 Section 2.3.1)
        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(oAuthConfig.getClientId(), clientSecret);
        headers.set(CORRELATION_HEADER, APIUtils.getCorrelationID());
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("token", token);

        HttpEntity entity = new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.exchange(
                oAuthConfig.getIntrospectionEndpoint(),
                HttpMethod.POST,
                entity,
                String.class);

        return buildIntrospectionResponse(response);

    }

    private IntrospectionResponse buildIntrospectionResponse(ResponseEntity<String> httpResponse)
            throws OAuthClientException {

        if (httpResponse == null) {
            throw new OAuthClientException(ERROR_INTROSPECTION_RESPONSE_IS_NULL);
        }

        if (httpResponse.getStatusCode() == HttpStatus.UNAUTHORIZED ||
                httpResponse.getStatusCode() == HttpStatus.FORBIDDEN) {
            throw new OAuthClientException(ERROR_AUTHENTICATING_INTROSPECTION_ENDPOINT);
        }

        if (httpResponse.getStatusCode() == HttpStatus.NOT_FOUND) {
            throw new OAuthClientException(ERROR_NON_EXISTING_TENANT_DOMAIN);
        }

        try {
            ObjectMapper objectMapper = new ObjectMapper();
            IntrospectionResponse introspectionResponse = new IntrospectionResponse();
            JsonNode response = objectMapper.readTree(httpResponse.getBody());
            introspectionResponse.setActive(response.get(ACTIVE).asBoolean());
            if (!introspectionResponse.isActive()) {
                if (LOG.isDebugEnabled()) {
                    LOG.debug("The provided token is not 'active'");
                }
                // If active state is false, then username information will not be in the response.
                return introspectionResponse;
            }

            // Extract the scopes.
            Set<String> scopes = response.get(SCOPE) != null
                    ? new HashSet<>(Arrays.asList(response.get(SCOPE)
                    .asText().split("\\s+")))
                    : null;

            // Set the scopes.
            introspectionResponse.setScopes(scopes);

            String username = response.get(USERNAME_ATTRIBUTE_KEY).asText();
            if (StringUtils.isBlank(username)) {
                throw new OAuthClientException(ERROR_VALIDATING_ACCESS_TOKEN);
            }

            // Extract the username without the tenant domain.
            introspectionResponse.setUsername(username.substring(0, username.lastIndexOf("@")).split("/")[1]);

            // Extract the tenant domain.
            introspectionResponse.setTenantDomain(username.substring(username.lastIndexOf("@") + 1));

            // Extract the issued organization.
            if (response.get(ORG_ID) != null) {
                introspectionResponse.setOrgId(
                        response.get(ORG_ID).asText());
            }

            if (LOG.isDebugEnabled()) {
                LOG.debug("Token introspection completed successfully for organization: " +
                        introspectionResponse.getTenantDomain());
            }
            LOG.info("Token introspection completed successfully");
            return introspectionResponse;
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
