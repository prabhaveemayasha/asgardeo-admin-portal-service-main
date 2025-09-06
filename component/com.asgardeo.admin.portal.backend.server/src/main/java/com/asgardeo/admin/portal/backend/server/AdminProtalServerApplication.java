/*
 * Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
 * This software is the property of WSO2 LLC. and its suppliers, if any.
 * Dissemination of any information or reproduction of any material contained
 * herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
 * You may not alter or remove any copyright or other notice from copies of this content.
 */
package com.asgardeo.admin.portal.backend.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Spring boot application class.
 */
@SpringBootApplication
@ComponentScan(basePackages = {
        "com.asgardeo.admin.portal.backend.server",
        "com.asgardeo.admin.portal.backend.restapi",
        "com.asgardeo.admin.portal.backend.core",
        "com.asgardeo.admin.portal.backend.common"
})
public class AdminProtalServerApplication {

    public static void main(String[] args) {

        SpringApplication.run(AdminProtalServerApplication.class, args);
    }
}
