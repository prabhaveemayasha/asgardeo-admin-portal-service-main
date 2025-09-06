/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * This class represents the response model for Salesforce query results.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class SalesForceQueryResponse {

    private int totalSize;
    private boolean done;
    private Object[] records;

    private SalesForceQueryResponse() {
    }

    @JsonCreator
    public SalesForceQueryResponse(
            @JsonProperty("totalSize") int totalSize,
            @JsonProperty("done") boolean done,
            @JsonProperty("records") Object[] records
                                  ) {
        this.totalSize = totalSize;
        this.done = done;
        this.records = records;
    }

    public int getTotalSize() {
        return totalSize;
    }

    public void setTotalSize(int totalSize) {
        this.totalSize = totalSize;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public Object[] getRecords() {
        return records;
    }

    public void setRecords(Object[] records) {
        this.records = records;
    }

}
