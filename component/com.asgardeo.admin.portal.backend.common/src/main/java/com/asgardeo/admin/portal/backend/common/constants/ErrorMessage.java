/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.common.constants;

/**
 * Error codes for Common component.
 */
public enum ErrorMessage {

    ERROR_OAUTH_CONFIG_NOT_PROVIDED("AAP_0000", "OAuth configuration not provided", "OAuth 2.0 configuration is not provided."),
    ERROR_INTROSPECTION_RESPONSE_IS_NULL("AAP_0001", "Introspection response is null", "The introspection response is null."),
    ERROR_CANNOT_GET_SECRET("AAP_0002", "Cannot get secret", "Unable to retrieve the secret."),
    ERROR_VALIDATING_ACCESS_TOKEN("AAP_0003", "Error validating access token", "Error occurred while validating the access token."),
    ERROR_AUTHENTICATING_INTROSPECTION_ENDPOINT("AAP_0004", "Error authenticating introspection endpoint", "Error occurred while authenticating the introspection endpoint."),
    ERROR_NON_EXISTING_TENANT_DOMAIN("AAP_0005", "Non-existing tenant domain", "The tenant domain does not exist."),
    ERROR_CLIENT_SECRET_NOT_PROVIDED("AAP_0006", "Client secret not provided", "The client secret is not provided."),
    ERROR_INTROSPECTION_NOT_PROVIDED("AAP_0007", "Introspection not provided", "The introspection is not provided."),
    ERROR_INTROSPECTION_TOKEN_NOT_PROVIDED("AAP_0008", "Introspection token not provided", "The introspection token is not provided."),
    ERROR_TOKEN_IS_NOT_ACTIVE("AAP_0009", "Token is not active", "The token is not active."),
    ERROR_INVALID_REQUEST_BODY("AAP_0010", "Invalid request body", "The request body is invalid."),
    ERROR_REQUEST_BODY_IS_NULL("AAP_0011", "Request body is null", "The request body is null."),
    ERROR_ORGANIZATION_DELETION_REQUEST_ALL_READY_EXISTS("AAP_0012", "Organization deletion request already exists", "The organization deletion request already exists."),
    ERROR_REQUEST_ALREADY_RESOLVED("AAP_0013", "Tier update request already exists", "The tier update request already exists."),
    ERROR_FAILED_TO_CREATE_REQUEST("AAP_0014", "Failed to create request", "Failed to create the request."),
    ERROR_FAILED_TO_FETCH_REQUEST_DATA("AAP_0015", "Failed to fetch request data", "Failed to fetch the request data."),
    ERROR_TIER_UPDATE_REQUEST_ALL_READY_EXISTS("AAP_0016", "Tier update request already exists", "The tier update request already exists."),
    ERROR_FAILED_TO_DELETE_USER("AAP-0017", "Failed to delete user", "Failed to delete the user"),
    ERROR_ORGANIZATION_DOESNT_BELONG_TO_USER("AAP_0018", "Organization doesn't belong to user", "The organization doesn't belong to the user."),
    ERROR_FAILED_TO_GET_ACCESS_TOKEN("AAP_0019", "Failed to get access token", "Failed to retrieve the access token."),
    ERROR_FAILED_TO_GET_USER_INFO("AAP_0020", "Failed to get user info", "Failed to retrieve the user information."),
    ERROR_SALESFORCE_ACCESS_TOKEN_IS_NULL("AAP_0021", "Salesforce access token is null", "The Salesforce access token is null."),
    ERROR_NO_ASSOCIATION_FOUND_FOR_USER("AAP_0022", "No association found for user", "No association found for the user %s."),
    ERROR_FAILED_TO_FETCH_SALESFORCE_ACCESS_TOKEN("AAP_0023", "Failed to fetch Salesforce access token", "Failed to retrieve the Salesforce access token."),
    ERROR_AUTHORIZATION_DENIED("AAP_0024", "Authorization denied", "Authorization denied for the user."),
    ERROR_CODE_ERROR_CREATING_SSL_SOCKET_CONTEXT("AAP_1500", "Error creating SSL socket context", "Error occurred while creating SSL socket context."),
    ERROR_CODE_KEYSTORE_LOCATION_NOT_CONFIGURED("AAP_1501", "Keystore location not configured", "The keystore location is not configured."),
    ERROR_CODE_KEYSTORE_TYPE_NOT_CONFIGURED("AAP_1502", "Keystore type not configured", "The keystore type is not configured."),
    ERROR_GETTING_KEY_MANAGER_FILES("AAP_1504", "Error getting key manager files", "Error occurred while getting key manager files."),
    ERROR_CODE_TRUSTSTORE_NOT_CONFIGURED("AAP_1505", "Truststore not configured", "The truststore is not configured."),
    ERROR_GETTING_TRUST_MANAGER_FILES("AAP_1506", "Error getting trust manager files", "Error occurred while getting trust manager files."),
    ERROR_CODE_KEYSTORE_PASSWORD_IS_NULL("AAP_1507", "Keystore password is null", "The keystore password is null."),
    ERROR_JSON_PARSING_ERROR("AAP_1508", "Error parsing JSON", "Error occurred while parsing JSON."),
    ERROR_FAILED_TO_DELETE_ORGAIZATION("AAP_1509", "Failed to delete organization", "Failed to delete the organization."),
    ERROR_FAILED_TO_DEACTIVATE_ORGANIZATION("AAP_1510", "Failed to deactivate organization", "Failed to deactivate the organization."),
    ERROR_FAILED_TO_DELETE_ORGAIZATION_METADATA("AAP_1511", "Failed to delete organization metadata", "Failed to delete the organization metadata."),
    ERROR_FAILED_TO_DELETE_FROM_CENTRAL_ORG("AAP_1512", "Failed to delete from central organization", "Failed to delete from the central organization."),
    ERROR_FAILED_TO_BUILD_SALESFORCE_URI("AAP_1513", "Failed to build Salesforce URI", "Failed to build Salesforce URI for the organization."),
    ERROR_INVALID_ID_FORMAT("AAP_1514", "Invalid ID format", "The provided ID format is invalid."),
    ERROR_FAILED_TO_DELETE_REQUEST("AAP_1515", "Failed to delete request", "Failed to delete the request."),
    ERROR_FAILED_TO_FETCH_SALESFORCE_DATA("AAP_1516", "Failed to fetch Salesforce data", "Failed to retrieve the Salesforce data."),
    ERROR_FAILED_TO_EXECUTE_QUERY("AAP_1517", "Failed to execute query", "Failed to execute the query."),
    ERROR_REQUEST_ALREADY_EXISITS("AAP-10000", "Request already exists", "Request already exists for the user: %s with domain name: %s"),
    ERROR_USER_HAS_ASSOCIATED_TENANTS("AAP-10002", "User has associated tenants", "User has associated tenants. Please delete the associated tenants before deleting the user: %s"),
    ERROR_CODE_NO_USER_FOUND("AAP-10001", "No user found",
                                     "No user found with username: %s"),
    ERROR_CODE_EXISTING_DOMAIN_NAME("AAP-10007", "Tenant domain name already exists",
                                            "Tenant domain name: %s already exists in the system"),
    ERROR_CODE_INVALID_DOMAIN_NAME("AAP-10010", "Invalid tenant domain",
                                           "Invalid tenant domain: %s"),
    ERROR_CODE_TENANT_LIMIT_REACHED("AAP-10013", "Unable to create a tenant",
                                            "Maximum number of allowed tenants have been reached"),
    ERROR_CODE_INVALID_TIER_REQUEST_FOR_SUPER_TENANT("AAP-10016", "Invalid tenant domain carbon.super",
                                                             "Tier details cannot be retrieved for the tenant domain carbon.super"),
    ERROR_CODE_USER_CANNOT_DELETE_REQUEST("AAP-10017", "User cannot delete the request",
                                                  "User cannot delete the request because the user has not created the request"),
    ERROR_CODE_ERROR_ADDING_TENANT("AAP-15001", "Error while creating the tenant",
                                           "Server encountered an error while creating the tenant for user: %s with domain name: %s"),
    ERROR_CODE_ERROR_PROCESSING_TENANT_REQUEST("AAP-15008", "Error while creating the tenant request",
                                                       "Server encountered an error while creating the tenant request domain name: %s"),
    ERROR_CODE_EMPTY_TENANT_LOCATION("AAP-15009", "Tenant created location returned empty",
                                             "Tenant location returned empty for tenant: %s"),
    ERROR_CODE_ERROR_GETTING_TENANT_INFO("AAP-15015", "Error getting tenant information",
                                                 "Error occurred while getting the information of the tenant: %s"),
    ERROR_CODE_EMPTY_TENANT_LIST("AAP-15016", "No tenant information",
                                         "No results returned for tenant: %s"),
    ERROR_CODE_EMPTY_TENANT_UUID_IN_RESPONSE("AAP-15017", "Empty tenant UUID in the response",
                                                     "Tenant UUID was not found for tenant: %s"),
    ERROR_CODE_CHECK_TENANT_DOMAIN_EXISTENCE("AAP-15019", "Error checking the tenant domain existence",
                                                     "Error occurred while checking the existence of the tenant domain: %s"),
    ERROR_GETTING_SUBSCRIPTION("AAP-15029", "Error getting the subscription",
                                       "Error getting subscription of the organization: %s"),
    ERROR_GETTING_ORGANIZATION_TIER_DETAILS("AAP-15030", "Error getting the organization tier details",
                                                    "Error getting organization tier details."),
    ERROR_SCIM_CALL_FAILED("AAP-15031", "SCIM call failed",
                                   "Error occurred while making the SCIM call to the endpoint"),
                                   ERROR_FAILED_TO_GET_TIER_INFO("AAP-15032", "Failed to get tier information","Failed to get tier information."),
                                   ERROR_INVALID_REQUEST_PARAMETERS("AAP-15033", "Invalid request parameters","Invalid request parameters.");
    private final String code;
    private final String message;
    private final String description;

    ErrorMessage(String code, String message, String description) {
        this.code = code;
        this.message = message;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return code + " : " + message;
    }
}
