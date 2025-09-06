# Asgardeo Admin Portal Service

## Overview
The **Asgardeo Admin Portal Service** is a backend service that provides administrative capabilities for managing tenants and subscriptions in the **Asgardeo**. The service is built using **Spring Boot** and integrates with **Microsoft SQL Server** and **Salesforce**.

## Features
- Tenant deletion
- Tier updates

## Setup

### **Prerequisites**
- Java 17+
- Maven 3+
- Microsoft SQL Server
- Asgardeo account
- Salesforce app with API credentials 
- Tenant-mgt-service and Subscription service

### **Installation Steps**

1. **Clone the repository:**
   ```sh
   git clone https://github.com/wso2-enterprise/asgardeo-admin-portal-service.git
   cd asgardeo-admin-portal-service
   ```
2. **Configure the application properties:**
   - Update `src/main/resources/application.properties` with your Asgardeo API keys, OAuth credentials, database settings, security configurations, and Salesforce integration details.
   - Example configuration:
     ```properties
     server.port=8081
     spring.config.import=classpath:scopes.yaml
     admin-portal.cors.allowedOrigins=<allowed-origins>
     admin-portal.oauth.client-id=<client-id>
     admin-portal.oauth.client-secret-file-path=<client-secret-file-path>
     spring.datasource.url=<jdbc-url>
     spring.datasource.username=<db-username>
     spring.datasource.password=<db-password>
     ```
3. **Configure SSL certificates:**
   - Place your keystore and truststore files in `src/main/resources` and update the paths in `application.properties`:
     ```properties
     server.ssl.key-store=classpath:<keystore-filename>
     server.ssl.key-store-type=PKCS12
     http.client.ssl.trust-store-location=classpath:<truststore-filename>
     http.client.ssl.trust-store-password=<trust-store-password>
     ```
4. **Generate Keystore and Truststore:**
   - **Generate a keystore:**
     ```sh
     keytool -genkey -alias mykeystore -keyalg RSA -keystore keystore.p12 -storetype PKCS12 -keysize 2048
     ```
   - **Generate a truststore:**
     ```sh
     keytool -import -file certificate.crt -alias mytruststore -keystore truststore.p12 -storetype PKCS12
     ```
   - **Add required certificates to the truststore:**
      - Add the certificates of **tenant-mgt-service** and **subscription service**:
        ```sh
        keytool -import -file tenant-mgt-service.crt -alias tenant-mgt-service -keystore truststore.p12 -storetype PKCS12
        keytool -import -file subscription-service.crt -alias subscription-service -keystore truststore.p12 -storetype PKCS12
        ```
   - **Ensure that your own certificate is added to the tenant-mgt-service and subscription service truststores as well.**
   - Move these files to `src/main/resources/` and reference them in `application.properties`.

5. **Build and run the application:**
   ```sh
   mvn clean install
   mvn spring-boot:run
   ```
6. **Verify the health check endpoint:**
   ```sh
   curl -X GET http://localhost:8081/health
   ```
7. **Database Configuration:**
   - Ensure Microsoft SQL Server is running.
   - Create the required database schema before running the application. Use the provided SQL script in `[SqlScripts](component/com.asgardeo.admin.portal.backend.core/src/main/resources/SqlScripts)`.
   - Example validation query:
     ```sql
     SELECT 1;
     ```
8. **Salesforce Integration:**
   - Configure Salesforce API credentials in `application.properties`:
     ```properties
     salesforce.instanceUrl=<salesforce-instance-url>
     salesforce.tokenUrl=<salesforce-token-url>
     salesforce.clientId=<salesforce-client-id>
     salesforce.clientSecret=<salesforce-client-secret>
     ```

## Health Check Endpoint
The application includes a health check endpoint that monitors system health and Asgardeo API connectivity.

### **Endpoint**
```
GET /health
```

### **Response Example**
```json
{
    "service": "Asgardeo Admin Portal",
    "status": "UP",
    "timestamp": "2025-03-18T12:34:56Z",
    "asgardeoApiStatus": "UP"
}
```

## Security Configuration
Health check endpoints are secured through **Spring Security** but can be configured for public access.

### **Allowed Health Endpoints**
Configured in `application.properties`:
```properties
security.health.endpoints=/health
```

## Logging
Logging levels can be configured in **application.properties**:
```properties
logging.level.root=INFO
logging.level.org.springframework.security=DEBUG
logging.level.org.springframework.security.web.FilterChainProxy=TRACE
```

## License
This project is licensed under the **WSO2 License** - see the [LICENSE](LICENSE) file for details.

---