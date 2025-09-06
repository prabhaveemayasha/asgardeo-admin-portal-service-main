/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.server.filter;

import com.asgardeo.admin.portal.backend.common.model.IntrospectionResponse;
import com.asgardeo.admin.portal.backend.common.oauth.IntrospectionHandler;
import com.asgardeo.admin.portal.backend.common.secret.Secrets;
import com.asgardeo.admin.portal.backend.server.config.OAuthConfigBean;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.filter.GenericFilterBean;

import java.util.List;
import java.util.stream.Collectors;

import static com.asgardeo.admin.portal.backend.server.filter.constants.FilterConstants.AUTHORIZATION_HEADER_NAME;
import static com.asgardeo.admin.portal.backend.server.filter.constants.FilterConstants.AUTHORIZATION_HEADER_PREFIX;
import static com.asgardeo.admin.portal.backend.server.filter.constants.FilterConstants.HEALTH_CHECK_URL;
import static com.asgardeo.admin.portal.backend.server.filter.constants.FilterConstants.HTTP_OPTIONS_METHOD;
import static com.asgardeo.admin.portal.backend.server.filter.constants.FilterConstants.TENANT_DOMAIN_ATTRIBUTE_KEY;
import static com.asgardeo.admin.portal.backend.server.filter.constants.FilterConstants.USERNAME_ATTRIBUTE_KEY;

/**
 * Authentication filter for the Asgardeo Admin Portal Service.
 */
@Component
@Order(1)
public class AuthenticationFilter extends GenericFilterBean {

    private static final Logger LOG = LogManager.getLogger(AuthenticationFilter.class);

    private final OAuthConfigBean oAuthConfigBean;

    @Value("${admin-portal.tenant.domain}")
    private String adminPortalTenantDomain;

    @Autowired
    private Secrets secrets;

    @Autowired
    private RestTemplate restTemplate;

    /**
     * Constructor of the AuthenticationFilter class.
     *
     * @param oAuthConfigBean OAuth2 configuration bean. {@link OAuthConfigBean}
     */
    @Autowired
    public AuthenticationFilter(OAuthConfigBean oAuthConfigBean) {

        this.oAuthConfigBean = oAuthConfigBean;

        LOG.debug("Authentication filter successfully engaged.");

    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain) {

        HttpServletRequest servletRequest = (HttpServletRequest) request;
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;
        String tenantDomain = "";

        try {

            // Allow health check requests to pass through without authentication.
            if (servletRequest.getRequestURI().contains(HEALTH_CHECK_URL)) {

                LOG.debug("Allowing health check request to pass through without authentication.");

                filterChain.doFilter(request, response);
                return;
            }

            //allow swagger-ui to pass through without authentication
            if (servletRequest.getRequestURI().contains("/swagger-ui.html") ||
                    servletRequest.getRequestURI().contains("/swagger-ui/") ||
                    servletRequest.getRequestURI().contains("/v3/api-docs")) {

                LOG.debug("Allowing swagger-ui request to pass through without authentication.");

                filterChain.doFilter(request, response);
                return;
            }

            // Allow HTTP OPTIONS requests to pass through without authentication.
            if (servletRequest.getMethod().equals(HTTP_OPTIONS_METHOD)) {

                LOG.debug("Allowing HTTP OPTIONS request to pass through without authentication.");

                filterChain.doFilter(request, response);
                return;
            }

            // Extract the authorization header from the request.
            String authorizationHeader = servletRequest.getHeader(AUTHORIZATION_HEADER_NAME);

            // If the authorization header is null, the request is unauthorized.
            if (StringUtils.isBlank(authorizationHeader)) {
                if (LOG.isDebugEnabled()) {
                    LOG.debug("Authorization header is missing in the request.");
                }
                httpServletResponse.reset();
                httpServletResponse.setStatus(HttpStatus.UNAUTHORIZED.value());
                return;
            }

            // Extract the introspection endpoint for the tenant.
            String tenantedIntrospectionEndpoint = oAuthConfigBean.getIntrospectionEndpoint();

            if (LOG.isDebugEnabled()) {
                LOG.debug("Introspection endpoint for tenant is set to: " + tenantedIntrospectionEndpoint + ".");
            }

            // Introspect the token.
            IntrospectionHandler introspectionHandler =
                    new IntrospectionHandler(tenantedIntrospectionEndpoint, oAuthConfigBean, secrets, restTemplate);
            String accessToken = authorizationHeader.replaceFirst(AUTHORIZATION_HEADER_PREFIX, "");
            IntrospectionResponse introspectionResponse = introspectionHandler.introspect(accessToken);

            // If the introspection response is null, the introspection request failed.
            tenantDomain = introspectionResponse.getTenantDomain();

            // If the token is invalid, the request is unauthorized.
            if (!isTokenValid(introspectionResponse)) {
                httpServletResponse.reset();
                httpServletResponse.setStatus(HttpStatus.UNAUTHORIZED.value());

                LOG.debug("Authorization denied due to invalid token");

            }
            // If the tenant domain is not the admin portal tenant domain, the request is unauthorized.
            else if (!tenantDomain.equals(adminPortalTenantDomain)) {
                httpServletResponse.reset();
                httpServletResponse.setStatus(HttpStatus.UNAUTHORIZED.value());

                if (LOG.isDebugEnabled()) {
                    LOG.debug("Authorization denied for tenant: " + tenantDomain);
                }
            } else {
                if (LOG.isDebugEnabled()) {
                    LOG.debug("Successfully authenticated the request from the organization: " + tenantDomain);
                }
                request.setAttribute(USERNAME_ATTRIBUTE_KEY, introspectionResponse.getUsername());
                request.setAttribute(TENANT_DOMAIN_ATTRIBUTE_KEY, introspectionResponse.getTenantDomain());

                String username = introspectionResponse.getUsername();
                List<SimpleGrantedAuthority> roles =
                        introspectionResponse.getScopes().stream().map(SimpleGrantedAuthority::new)
                                .collect(Collectors.toList());

                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(username, null, roles);
                SecurityContextHolder.getContext().setAuthentication(authToken);

                if (LOG.isDebugEnabled()) {
                    LOG.debug("Successfully authenticated and set SecurityContext for user: " + username);
                }

                filterChain.doFilter(request, response);
            }

        } catch (ServletException e) {
            if (LOG.isDebugEnabled()) {
                LOG.debug("Error occurred while processing the request for tenant: " + tenantDomain, e);
            }

            httpServletResponse.reset();
            httpServletResponse.setStatus(HttpStatus.FORBIDDEN.value());

        } catch (Throwable e) {
            if (LOG.isDebugEnabled()) {
                LOG.debug("Error occurred when processing the request for tenant: " + tenantDomain, e);
            }
            LOG.error("Error occurred when processing the request for tenant: " + e);
            httpServletResponse.reset();
            httpServletResponse.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        }
    }

    private boolean isTokenValid(IntrospectionResponse introspectionResponse) {

        // If the token is not active.
        if (!introspectionResponse.isActive()) {
            if (LOG.isDebugEnabled()) {
                LOG.debug("Token for tenant: " + introspectionResponse.getTenantDomain() + " is not active");
            }
            return false;
        }
        LOG.info("Authorization successful for tenant");

        return true;
    }
}
