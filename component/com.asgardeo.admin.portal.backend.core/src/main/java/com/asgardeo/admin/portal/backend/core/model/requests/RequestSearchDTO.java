/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.requests;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * This class represents the request body for requester-related operations.
 * It contains the username of the requester, search query, status, page number, and limit.
 */
public class RequestSearchDTO {
    private String username;

    private String searchQuery;

    private String status;

    private Integer page;

    private Integer limit;

    public String getUsername() {

        return username;
    }

    public void setUsername(String username) {

        this.username = username;
    }

    public String getSearchQuery() {

        return searchQuery;
    }

    public void setSearchQuery(String searchQuery) {

        this.searchQuery = searchQuery;
    }

    public String getStatus() {

        return status;
    }

    public void setStatus(String status) {

        this.status = status;
    }

    public Integer getPage() {

        return page;
    }

    public void setPage(Integer page) {

        this.page = page;
    }

    public Integer getLimit() {

        return limit;
    }

    public void setLimit(Integer limit) {

        this.limit = limit;
    }
}
