/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model.response;

/**
 * This class represents the response model for Salesforce tier update approval requests.
 */
public class SalesforceApproverDataDTO {
    private String organizationName;
    private String companyName;
    private String country;
    private String salesRegion;
    private String salesSubRegion;
    private String arrValue;
    private String technicalOwner;
    private String accountManager;
    private String opportunityName;


    public SalesforceApproverDataDTO() {

    }

    public String getOrganizationName() {

        return organizationName;
    }

    public void setOrganizationName(String organizationName) {

        this.organizationName = organizationName;
    }

    public String getCompanyName() {

        return companyName;
    }

    public void setCompanyName(String companyName) {

        this.companyName = companyName;
    }

    public String getCountry() {

        return country;
    }

    public void setCountry(String country) {

        this.country = country;
    }

    public String getSalesRegion() {

        return salesRegion;
    }

    public void setSalesRegion(String salesRegion) {

        this.salesRegion = salesRegion;
    }

    public String getSalesSubRegion() {

        return salesSubRegion;
    }

    public void setSalesSubRegion(String salesSubRegion) {

        this.salesSubRegion = salesSubRegion;
    }

    public String getArrValue() {

        return arrValue;
    }

    public void setArrValue(String arrValue) {

        this.arrValue = arrValue;
    }

    public String getTechnicalOwner() {

        return technicalOwner;
    }

    public void setTechnicalOwner(String technicalOwner) {

        this.technicalOwner = technicalOwner;
    }

    public String getAccountManager() {

        return accountManager;
    }

    public void setAccountManager(String accountManager) {

        this.accountManager = accountManager;
    }

    public String getOpportunityName() {

        return opportunityName;
    }

    public void setOpportunityName(String opportunityName) {

        this.opportunityName = opportunityName;
    }
}
