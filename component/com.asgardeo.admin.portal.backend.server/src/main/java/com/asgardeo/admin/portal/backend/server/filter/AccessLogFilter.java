/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.server.filter;

import com.asgardeo.admin.portal.backend.common.utils.APIUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.GenericFilterBean;

import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import static com.asgardeo.admin.portal.backend.common.constants.CommonConstants.CORRELATION_HEADER;
import static com.asgardeo.admin.portal.backend.common.constants.CommonConstants.CORRELATION_ID_KEY;

/**
 * Filter for logging access logs for all HTTP requests.
 */
@Component
@Order(1)
public class AccessLogFilter extends GenericFilterBean {

    private static final Logger ACCESS_LOG = LogManager.getLogger("ACCESS_LOG");
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss Z");

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        long startTime = System.currentTimeMillis();
        
        try {
            // Associate correlation ID with the current thread
            Map<String, String> contextMap = new HashMap<>();

            // Get the correlation ID from the request or generate a new one
            if(!StringUtils.isBlank(httpRequest.getHeader(CORRELATION_HEADER))) {
                contextMap.put(CORRELATION_ID_KEY, httpRequest.getHeader(CORRELATION_HEADER));
            } else {
                contextMap.put(CORRELATION_ID_KEY, APIUtils.getCorrelationID());
            }
            associateWithThread(contextMap);
            
            // Continue with the request
            chain.doFilter(request, response);
            
        } finally {
            // Log the access information
            long duration = System.currentTimeMillis() - startTime;
            publishAccessLog(httpRequest, httpResponse, duration);
            
            // Clean up thread context
            ThreadContext.remove(CORRELATION_ID_KEY);
        }
    }

    private void associateWithThread(Map<String, String> contextMap) {
        contextMap.forEach(ThreadContext::put);
    }

    private void publishAccessLog(HttpServletRequest request, HttpServletResponse response,
                                  long duration) {
        
        String timestamp = ZonedDateTime.now().format(DATE_TIME_FORMATTER);
        String remoteHost = request.getRemoteHost();
        String method = request.getMethod();
        String uri = request.getRequestURI();
        String query = request.getQueryString();
        int status = response.getStatus();
        String userAgent = request.getHeader("User-Agent");
        
        StringBuilder logMessage = new StringBuilder()
            .append(remoteHost).append(" ")
            .append("[").append(timestamp).append("] ")
            .append(method).append(" ")
            .append(uri)
            .append(query != null ? "?" + query : "").append(" ")
            .append(status).append(" ")
            .append(userAgent != null ? userAgent : "-").append(" ")
            .append(duration);

        ACCESS_LOG.info(logMessage.toString());
    }
}
