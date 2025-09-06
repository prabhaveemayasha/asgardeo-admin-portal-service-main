/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */

-- Check if database exists, if not create it
IF
NOT EXISTS(SELECT 1 FROM SYS.DATABASES WHERE NAME = 'ASG_ADMIN_PORTAL_DB')
BEGIN
    CREATE
DATABASE ASG_ADMIN_PORTAL_DB;
END

-- Use the database
USE
ASG_ADMIN_PORTAL_DB;

-- Create AAP_REQUEST table if it doesn't exist
IF
NOT EXISTS (SELECT 1 FROM SYS.OBJECTS WHERE OBJECT_ID = OBJECT_ID(N'[DBO].[AAP_REQUEST]') AND TYPE IN (N'U'))
BEGIN
CREATE TABLE AAP_REQUEST
(
    request_id         UNIQUEIDENTIFIER PRIMARY KEY DEFAULT NEWID(),
    requester_username VARCHAR(128) NOT NULL,
    request_identifier VARCHAR(128) NOT NULL,
    request_type       VARCHAR(50)  NOT NULL CHECK (request_type IN ('tier_update', 'tenant_deletion', 'user_deletion')),
    request_status     VARCHAR(20)  NOT NULL CHECK (request_status IN ('pending', 'approved', 'rejected')),
    request_properties NVARCHAR(MAX)   NOT NULL,
    created_time       DATETIME2    NOT NULL        DEFAULT SYSDATETIME(),
    updated_time       DATETIME2    NOT NULL        DEFAULT SYSDATETIME(),
    INDEX              IDX_REQUEST_STATUS (request_status),
    INDEX              IDX_REQUEST_TYPE (request_type),
    INDEX              IDX_REQUEST_IDENTIFIER (request_identifier)
);
END

-- Create AAP_APPROVER table if it doesn't exist
IF
NOT EXISTS (SELECT 1 FROM SYS.OBJECTS WHERE OBJECT_ID = OBJECT_ID(N'[DBO].[AAP_APPROVER]') AND TYPE IN (N'U'))
BEGIN
CREATE TABLE AAP_APPROVER
(
    request_id        UNIQUEIDENTIFIER NOT NULL,
    approver_username VARCHAR(255)     NOT NULL,
    remark            NVARCHAR(MAX)    NULL,
    PRIMARY KEY (request_id, approver_username),
    FOREIGN KEY (request_id) REFERENCES AAP_REQUEST (request_id) ON DELETE CASCADE,
    INDEX             IDX_APPROVER_USERNAME (approver_username)
);
END


-- Create or alter trigger for automatic timestamp update
IF
EXISTS (SELECT 1 FROM sys.triggers WHERE name = 'trg_UpdateTimestamp')
DROP TRIGGER trg_UpdateTimestamp;


CREATE TRIGGER trg_UpdateTimestamp
    ON AAP_REQUEST
    AFTER
UPDATE
    AS
BEGIN
    SET
NOCOUNT ON;

UPDATE AAP_REQUEST
SET updated_time = SYSDATETIME() FROM AAP_REQUEST r
    INNER JOIN inserted i
ON r.request_id = i.request_id;
END;
