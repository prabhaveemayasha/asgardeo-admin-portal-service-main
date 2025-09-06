/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.server.config;

import com.asgardeo.admin.portal.backend.server.filter.AuthenticationFilter;
import com.asgardeo.admin.portal.backend.server.filter.AccessLogFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

import java.util.Arrays;
import java.util.List;

import static com.asgardeo.admin.portal.backend.server.filter.constants.FilterConstants.HEALTH_CHECK_URL;

/**
 * Security configuration class.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private AuthenticationFilter authenticationFilter;

    @Autowired
    private AccessLogFilter accessLogFilter;

    @Autowired
    private CorsConfig corsConfig;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .cors(cors -> {
                    CorsConfiguration corsConfiguration = new CorsConfiguration();
                    List<String> allowedOrigins = Arrays.asList(corsConfig.getAllowedOrigins().split(","));
                    corsConfiguration.setAllowedOrigins(allowedOrigins);
                    corsConfiguration.setAllowedMethods(Arrays.asList(corsConfig.getAllowedMethods().split(",")));
                    corsConfiguration.setAllowCredentials(corsConfig.isAllowCredentials());
                    corsConfiguration.setAllowedHeaders(Arrays.asList(corsConfig.getAllowedHeaders().split(",")));
                    corsConfiguration.setMaxAge(3600L);
                    cors.configurationSource(request -> corsConfiguration);
                })
                .csrf(csrf -> csrf.disable())
                .addFilterBefore(accessLogFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterAfter(authenticationFilter, AccessLogFilter.class)
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers(HEALTH_CHECK_URL, "/swagger-ui.html",
                            "/swagger-ui/**",
                            "/v3/api-docs/**",
                            "/v3/api-docs.yaml").permitAll();
                    auth.anyRequest().authenticated();
                });

        return http.build();
    }
}
