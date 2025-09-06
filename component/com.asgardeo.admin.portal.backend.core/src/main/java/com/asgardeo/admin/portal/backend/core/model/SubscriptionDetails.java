/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.model;

/**
 * This class represents the subscription details of an organization.
 */
public class SubscriptionDetails {
    private String mauCount;
    private String serviceProviderCount;
    private String idpCount;
    private String subOrgCount;
    private String supportLevel;
    private String usecase;

    public SubscriptionDetails() {
    }

    public SubscriptionDetails(String mauCount, String serviceProviderCount, String idpCount, String subOrgCount, String supportLevel, String usecase) {
        this.mauCount = mauCount;
        this.serviceProviderCount = serviceProviderCount;
        this.idpCount = idpCount;
        this.subOrgCount = subOrgCount;
        this.supportLevel = supportLevel;
        this.usecase = usecase;
    }

    public String getMauCount() {
        return mauCount;
    }

    public void setMauCount(String mauCount) {
        this.mauCount = mauCount;
    }

    public String getServiceProviderCount() {
        return serviceProviderCount;
    }

    public void setServiceProviderCount(String serviceProviderCount) {
        this.serviceProviderCount = serviceProviderCount;
    }

    public String getIdpCount() {
        return idpCount;
    }

    public void setIdpCount(String idpCount) {
        this.idpCount = idpCount;
    }

    public String getSubOrgCount() {
        return subOrgCount;
    }

    public void setSubOrgCount(String subOrgCount) {
        this.subOrgCount = subOrgCount;
    }

    public String getSupportLevel() {
        return supportLevel;
    }

    public void setSupportLevel(String supportLevel) {
        this.supportLevel = supportLevel;
    }

    public String getUsecase() {
        return usecase;
    }

    public void setUsecase(String usecase) {
        this.usecase = usecase;
    }

}
