/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

package com.asgardeo.admin.portal.backend.core.dao.impl;

import com.asgardeo.admin.portal.backend.common.constants.ErrorMessage;
import com.asgardeo.admin.portal.backend.common.exception.AdminPortalServerException;
import com.asgardeo.admin.portal.backend.common.utils.CommonUtils;
import com.asgardeo.admin.portal.backend.core.dao.AdminPortalDAO;
import com.asgardeo.admin.portal.backend.core.model.Request;
import com.asgardeo.admin.portal.backend.core.model.response.RequestDTO;
import com.asgardeo.admin.portal.backend.core.model.response.RequestsListDTO;
import com.asgardeo.admin.portal.backend.core.utils.SqlQueries;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Unified implementation of the AdminPortalDAO interface.
 * This class provides database operations for both request and approver related functionalities.
 */
@Repository
public class AdminPortalDAOImpl implements AdminPortalDAO {

    private static final Logger logger = LogManager.getLogger(AdminPortalDAOImpl.class);

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    // Request-related operations

    @Override
    public int addRequest(String requestUserId, String requestType, String requestIdentifier, String requestStatus,
                          String requestProperties) {
        try {
            return jdbcTemplate.update(
                    SqlQueries.INSERT_REQUEST,
                    ps -> {
                        ps.setString(1, requestUserId);
                        ps.setString(2, requestType);
                        ps.setString(3, requestIdentifier);
                        ps.setString(4, requestStatus);
                        ps.setString(5, requestProperties);
                    }
            );
        } catch (DataAccessException e) {
            logger.error("Failed to add request", e);
            return 0;
        }
    }

    @Override
    public void updateRequestStatus(String requestId, String requestStatus) throws AdminPortalServerException {
        try {
            jdbcTemplate.update(
                    SqlQueries.UPDATE_REQUEST,
                    ps -> {
                        ps.setString(1, requestStatus);
                        ps.setObject(2, requestId);
                    }
            );
        } catch (DataAccessException e) {
            logger.error("Failed to update request status", e);
            throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_EXECUTE_QUERY, e);
        }
    }

    @Override
    public RequestsListDTO findRequests(String username, String searchQuery, int page, int limit, String status)
            throws AdminPortalServerException {
        int offset = page * limit;

        try {
            MapSqlParameterSource parameters = new MapSqlParameterSource();
            parameters.addValue("username", StringUtils.isBlank(username) ? null : username);
            parameters.addValue("searchQuery", StringUtils.isBlank(searchQuery) ? null : "%" + searchQuery + "%");
            parameters.addValue("status", StringUtils.isBlank(status) ? null : status);
            parameters.addValue("offset", offset);
            parameters.addValue("limit", limit);

            List<RequestDTO> requests = namedParameterJdbcTemplate.query(
                    SqlQueries.GET_REQUESTS_MADE_FILTER,
                    parameters,
                    new GetRequestsMadeResponseRowMapper()
            );

            Integer totalCount = namedParameterJdbcTemplate.queryForObject(
                    SqlQueries.COUNT_REQUESTS_MADE_FILTER,
                    parameters,
                    Integer.class
            );
            return new RequestsListDTO(totalCount != null ? totalCount : 0, requests);
        } catch (DataAccessException e) {
            logger.error("Failed to find requests", e);
            throw new AdminPortalServerException(ErrorMessage.ERROR_FAILED_TO_EXECUTE_QUERY, e);
        }
    }

    @Override
    public List<Request> getOrganizationDeletionRequestsByName(String tenantName) {
        try {
            return jdbcTemplate.query(
                    SqlQueries.CHECK_FOR_EXISTING_TENANT_DELETION_REQUESTS,
                    ps -> ps.setString(1, tenantName),
                    new RequestRowMapper()
            );
        } catch (DataAccessException e) {
            logger.error("Failed to get organization deletion requests", e);
            return Collections.emptyList();
        }
    }

    @Override
    public Optional<Request> getRequestById(String requestId) {
        try {
            List<Request> results = jdbcTemplate.query(
                    SqlQueries.GET_REQUEST_BY_ID,
                    ps -> ps.setString(1, requestId),
                    new RequestRowMapper()
            );
            return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
        } catch (DataAccessException e) {
            logger.error("Failed to get request by ID", e);
            return Optional.empty();
        }
    }

    @Override
    public boolean deleteRequestById(String requestId) {
        try {
            int rowsAffected = jdbcTemplate.update(
                    SqlQueries.DELETE_REQUEST_BY_ID,
                    ps -> ps.setObject(1, requestId)
            );
            return rowsAffected > 0;
        } catch (DataAccessException e) {
            logger.error("Failed to delete request by ID", e);
            return false;
        }
    }

    @Override
    public List<Request> getExistingTierRequestsByName(String orgName) {
        try {
            return jdbcTemplate.query(
                    SqlQueries.CHECK_FOR_EXISTING_TIER_UPDATE_REQUESTS,
                    ps -> ps.setString(1, orgName),
                    new RequestRowMapper()
            );
        } catch (DataAccessException e) {
            logger.error("Failed to get existing tier requests by name", e);
            return Collections.emptyList();
        }
    }

    // Approver-related operations

    @Override
    public int setApprover(String requestId, String approverId) {
        try {
            return jdbcTemplate.update(
                    SqlQueries.INSERT_APPROVER,
                    ps -> {
                        ps.setString(1, requestId);
                        ps.setString(2, approverId);
                    }
            );
        } catch (DataAccessException e) {
            logger.error("Failed to set approver", e);
            return 0;
        }
    }

    @Override
    public String getApprover(String requestId) {
        try {
            return jdbcTemplate.queryForObject(
                    SqlQueries.GET_APPROVER_BY_REQUEST_ID,
                    new Object[]{requestId},
                    String.class
            );
        } catch (EmptyResultDataAccessException e) {
            // No approver found for this request
            return null;
        } catch (DataAccessException e) {
            logger.error("Failed to get approver", e);
            return null;
        }
    }

    @Override
    public String getRemarks(String requestId) {
        try {
            return jdbcTemplate.queryForObject(
                    SqlQueries.GET_REMARKS_BY_REQUEST_ID,
                    new Object[]{requestId},
                    (rs, rowNum) -> rs.getString("remark")
            );
        } catch (EmptyResultDataAccessException e) {
            // No remarks found for this request
            return null;
        } catch (DataAccessException e) {
            logger.error("Failed to get remarks", e);
            return null;
        }
    }

    @Override
    public int addRemarks(String requestId, String username, String remarks) {
        try {
            return jdbcTemplate.update(
                    SqlQueries.INSERT_REMARKS,
                    ps -> {
                        // Updated parameter order to match SQL: remarks, requestId, username
                        ps.setString(1, remarks);
                        ps.setString(2, requestId);
                        ps.setString(3, username);
                    }
            );
        } catch (DataAccessException e) {
            logger.error("Failed to add remarks", e);
            return 0;
        }
    }

    @Override
    public List<Request> getRequestByIdentifer(String subjectIdentifier, String requestType) {
        try {
            return jdbcTemplate.query(
                    SqlQueries.GET_REQUEST_BY_IDENTIFIER,
                    ps -> {
                        ps.setString(1, subjectIdentifier);
                        ps.setString(2, requestType);
                    },
                    new RequestRowMapper()
            );
        } catch (DataAccessException e) {
            logger.error("Failed to get request by identifier", e);
            return Collections.emptyList();
        }
    }

    // Row mappers

    private static class RequestRowMapper implements RowMapper<Request> {
        @Override
        public Request mapRow(ResultSet rs, int rowNum) throws SQLException {
            Request request = new Request();
            request.setRequestId(UUID.fromString(rs.getString("request_id")));
            request.setRequestUsername(rs.getString("requester_username"));
            request.setRequestType(rs.getString("request_type"));
            request.setRequestIdentifier(rs.getString("request_identifier"));
            request.setRequestStatus(rs.getString("request_status"));
            request.setRequestProperties(rs.getString("request_properties"));
            request.setCreatedTime(CommonUtils.parseDateTime(rs.getString("created_time")));
            request.setUpdatedTime(CommonUtils.parseDateTime(rs.getString("updated_time")));
            return request;
        }
    }

    private static class GetRequestsMadeResponseRowMapper implements RowMapper<RequestDTO> {
        @Override
        public RequestDTO mapRow(ResultSet rs, int rowNum) throws SQLException {
            RequestDTO request = new RequestDTO();
            request.setId(rs.getString("request_id"));
            request.setSubjectIdentifier(rs.getString("request_identifier"));
            request.setRequestedBy(rs.getString("requester_username"));
            request.setRequestedDate(CommonUtils.formatDateTime(rs.getString("created_time")));
            request.setRequestStatus(rs.getString("request_status"));
            request.setRequestType(rs.getString("request_type"));
            request.setResolvedBy(rs.getString("approver_username"));
            request.setResolvedDate(CommonUtils.formatDateTime(rs.getString("updated_time")));
            return request;
        }
    }
}