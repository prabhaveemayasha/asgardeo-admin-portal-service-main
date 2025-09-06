#
# Copyright (c) 2025, WSO2 LLC. (http://www.wso2.com).
#
# This software is the property of WSO2 LLC. and its suppliers, if any.
# Dissemination of any information or reproduction of any material contained
# herein in any form is strictly forbidden, unless permitted by WSO2 expressly.
# You may not alter or remove any copyright or other notice from copies of this content.
#

# remote image tag: eclipse-temurin:21.0.6_7-jdk-jammy image digest: "sha256:24a8854594eea72c16822953e6cb96c78d10fc3c77b7b8a60ce8e5ac440a2337"
# ACR image tag: acrasgardeomainshared001.azurecr.io/eclipse-temurin:21.0.6_7-jdk-jammy_2025-02-19_06-47-56

FROM acrasgardeomainshared001.azurecr.io/eclipse-temurin:21.0.6_7-jdk-jammy_2025-02-19_06-47-56@sha256:0abe89e6658c6ce537fd338f2ffd489c8549241640cc345a31f98d09430b0834
LABEL maintainer="Asgardeo Team"

# Set Docker image build arguments for user/group configurations
ARG USER=wso2
ARG USER_ID=10001
ARG USER_GROUP=wso2
ARG USER_GROUP_ID=10001
ARG USER_HOME=/home/${USER}

# Create the non-root user and group, and set MOTD login message
RUN \
    groupadd --system -g ${USER_GROUP_ID} ${USER_GROUP} \
    && useradd --system --create-home --home-dir ${USER_HOME} --no-log-init -g ${USER_GROUP_ID} -u ${USER_ID} ${USER} \
    && echo '[ ! -z "${TERM}" -a -r /etc/motd ] && cat /etc/motd' >> /etc/bash.bashrc; echo "Welcome to Asgardeo Admin Portal Service" > /etc/motd


COPY --chown=${USER}:${USER_GROUP} com.asgardeo.admin.portal.backend.server.jar ${USER_HOME}/com.asgardeo.admin.portal.backend.server.jar

# Set the user and working directory
USER ${USER_ID}
WORKDIR ${USER_HOME}

# Expose the port the application runs on
EXPOSE 8444

# Update the ENTRYPOINT to reference the correct location of application.properties
ENTRYPOINT ["java", "-jar", "com.asgardeo.admin.portal.backend.server.jar", "--spring.config.location=application.properties", "--logging.config=log4j2.properties"]
