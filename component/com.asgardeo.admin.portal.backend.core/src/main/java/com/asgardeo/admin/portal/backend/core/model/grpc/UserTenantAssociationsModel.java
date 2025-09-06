/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.grpc;

import com.fasterxml.jackson.annotation.JsonProperty;



import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * This model class represents the user tenant associations.
 */
public class UserTenantAssociationsModel {

    private Integer totalResults;
    private Integer startIndex;
    private Integer count;
    private List<AssociatedTenantModel> associatedTenants = null;


    /**
     * Number of results that match the listing operation.
     **/
    public UserTenantAssociationsModel totalResults(Integer totalResults) {

        this.totalResults = totalResults;
        return this;
    }

    @JsonProperty("totalResults")
    public Integer getTotalResults() {
        return totalResults;
    }
    public void setTotalResults(Integer totalResults) {
        this.totalResults = totalResults;
    }

    /**
     * Index of the first element of the page, which will be equal to offset + 1.
     **/
    public UserTenantAssociationsModel startIndex(Integer startIndex) {

        this.startIndex = startIndex;
        return this;
    }

    @JsonProperty("startIndex")
    public Integer getStartIndex() {
        return startIndex;
    }
    public void setStartIndex(Integer startIndex) {
        this.startIndex = startIndex;
    }

    /**
     * Number of elements in the returned page.
     **/
    public UserTenantAssociationsModel count(Integer count) {

        this.count = count;
        return this;
    }

    @JsonProperty("count")
    public Integer getCount() {
        return count;
    }
    public void setCount(Integer count) {
        this.count = count;
    }

    /**
     **/
    public UserTenantAssociationsModel associatedTenants(List<AssociatedTenantModel> associatedTenants) {

        this.associatedTenants = associatedTenants;
        return this;
    }

    @JsonProperty("associatedTenants")
    public List<AssociatedTenantModel> getAssociatedTenants() {
        return associatedTenants;
    }
    public void setAssociatedTenants(List<AssociatedTenantModel> associatedTenants) {
        this.associatedTenants = associatedTenants;
    }

    public UserTenantAssociationsModel addAssociatedTenantsItem(AssociatedTenantModel associatedTenantsItem) {
        if (this.associatedTenants == null) {
            this.associatedTenants = new ArrayList<>();
        }
        this.associatedTenants.add(associatedTenantsItem);
        return this;
    }



    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UserTenantAssociationsModel userTenantAssociationsModel = (UserTenantAssociationsModel) o;
        return Objects.equals(this.totalResults, userTenantAssociationsModel.totalResults) &&
                Objects.equals(this.startIndex, userTenantAssociationsModel.startIndex) &&
                Objects.equals(this.count, userTenantAssociationsModel.count) &&
                Objects.equals(this.associatedTenants, userTenantAssociationsModel.associatedTenants);
    }

    @Override
    public int hashCode() {
        return Objects.hash(totalResults, startIndex, count, associatedTenants);
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("class UserTenantAssociationsModel {\n");

        sb.append("    totalResults: ").append(toIndentedString(totalResults)).append("\n");
        sb.append("    startIndex: ").append(toIndentedString(startIndex)).append("\n");
        sb.append("    count: ").append(toIndentedString(count)).append("\n");
        sb.append("    associatedTenants: ").append(toIndentedString(associatedTenants)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {

        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n");
    }
}

