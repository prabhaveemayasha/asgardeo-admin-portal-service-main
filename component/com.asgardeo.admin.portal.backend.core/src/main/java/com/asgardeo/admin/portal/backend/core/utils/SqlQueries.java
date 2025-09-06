/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.utils;

/**
 * SQL query constants used in the application.
 * These queries are designed to work with Microsoft SQL Server.
 * Structured to support a consolidated DAO approach for both request and approver operations.
 */
public class SqlQueries {
    // Basic CRUD operations for requests
    public static final String INSERT_REQUEST = 
            "INSERT INTO AAP_REQUEST (" +
                "requester_username, request_type, request_identifier, " +
                "request_status, request_properties" +
            ") VALUES (?, ?, ?, ?, ?)";

    public static final String UPDATE_REQUEST = 
            "UPDATE AAP_REQUEST " +
            "SET request_status = ?, updated_time = SYSDATETIME() " +
            "WHERE request_id = ?";

    public static final String CHECK_FOR_EXISTING_TENANT_DELETION_REQUESTS = 
            "SELECT * " +
            "FROM AAP_REQUEST " +
            "WHERE request_identifier = ? " +
                "AND request_type = 'tenant_deletion' " +
                "AND request_status = 'pending'";

    public static final String GET_REQUEST_BY_ID = 
            "SELECT * " +
            "FROM AAP_REQUEST " +
            "WHERE request_id = ?";

    public static final String DELETE_REQUEST_BY_ID = 
            "DELETE FROM AAP_REQUEST " +
            "WHERE request_id = ?";

    public static final String CHECK_FOR_EXISTING_TIER_UPDATE_REQUESTS = 
            "SELECT * " +
            "FROM AAP_REQUEST " +
            "WHERE request_identifier = ? " +
                "AND request_type = 'tier_update' " +
                "AND request_status = 'pending'";

    // Approver related operations
    public static final String INSERT_APPROVER = 
            "INSERT INTO AAP_APPROVER(" +
                "request_id, approver_username, remark" +
            ") VALUES (?, ?, NULL)";

    public static final String GET_APPROVER_BY_REQUEST_ID = 
            "SELECT approver_username " +
            "FROM AAP_APPROVER " +
            "WHERE request_id = ?";

    // Remarks related operations
    public static final String GET_REMARKS_BY_REQUEST_ID = 
            "SELECT remark " +
            "FROM AAP_APPROVER " +
            "WHERE request_id = ?";

    public static final String GET_REQUEST_BY_IDENTIFIER =
            "SELECT * " +
            "FROM AAP_REQUEST " +
            "WHERE request_identifier = ? " +
                "AND request_type = ? " +
                "AND request_status = 'pending'";

    public static final String INSERT_REMARKS = 
            "UPDATE AAP_APPROVER " +
            "SET remark = ? " +
            "WHERE request_id = ? AND approver_username = ?";
    
    // Complex queries with filtering
    public static final String COUNT_REQUESTS_MADE_FILTER = 
            "WITH FilteredRequests AS (" +
                "SELECT " +
                    "r.request_id, r.requester_username, r.request_type, " +
                    "r.request_identifier, r.request_status, r.request_properties, " +
                    "r.created_time, r.updated_time, a.approver_username " +
                "FROM AAP_REQUEST r " +
                "LEFT JOIN AAP_APPROVER a ON r.request_id = a.request_id " +
                "WHERE (:username IS NULL OR r.requester_username = :username) " +
                    "AND (:status IS NULL OR r.request_status = :status) " +
                    "AND (:searchQuery IS NULL OR (" +
                        "r.requester_username LIKE CONCAT('%', :searchQuery, '%') OR " +
                        "r.request_type LIKE CONCAT('%', :searchQuery, '%') OR " +
                        "r.request_identifier LIKE CONCAT('%', :searchQuery, '%') OR " +
                        "r.request_status LIKE CONCAT('%', :searchQuery, '%') OR " +
                        "a.approver_username LIKE CONCAT('%', :searchQuery, '%')" +
                    "))" +
            ") " +
            "SELECT COUNT(*) FROM FilteredRequests";

    public static final String GET_REQUESTS_MADE_FILTER = 
            "SELECT r.*, a.approver_username " +
            "FROM AAP_REQUEST r " +
            "LEFT JOIN AAP_APPROVER a ON r.request_id = a.request_id " +
            "WHERE (:username IS NULL OR requester_username = :username) " +
                "AND (:searchQuery IS NULL OR (" +
                    "r.requester_username LIKE CONCAT('%', :searchQuery, '%') OR " +
                    "r.request_type LIKE CONCAT('%', :searchQuery, '%') OR " +
                    "r.request_identifier LIKE CONCAT('%', :searchQuery, '%') OR " +
                    "r.request_status LIKE CONCAT('%', :searchQuery, '%') OR " +
                    "a.approver_username LIKE CONCAT('%', :searchQuery, '%')" +
                ")) " +
                "AND (:status IS NULL OR r.request_status = :status) " +
            "ORDER BY created_time DESC " +
            "OFFSET :offset ROWS FETCH NEXT :limit ROWS ONLY";
}
