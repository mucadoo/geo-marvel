# Stage 1: Build the project using Maven
FROM maven:3.8.8-eclipse-temurin-8 AS builder

# Set the working directory inside the container
WORKDIR /app

# Copy the entire project to the container
COPY . .

# Package the EAR file
RUN mvn clean package -X

# Stage 2: Deploy the EAR file to WildFly
FROM jboss/wildfly:25.0.0.Final

# Set the working directory
WORKDIR /opt/jboss/wildfly

# Copy the EAR file from the builder stage to the deployment folder
COPY --from=builder /app/ear-module/target/ear-module-1.0-SNAPSHOT.ear standalone/deployments/

# Download and set up Derby client driver
RUN curl -O https://downloads.apache.org//db/derby/db-derby-10.14.2.0/db-derby-10.14.2.0-bin.zip \
    && unzip db-derby-10.14.2.0-bin.zip -d /opt/jboss/wildfly/derby \
    && rm db-derby-10.14.2.0-bin.zip

# Copy the CLI configuration file to the temporary folder
COPY wildfly-setup.cli /tmp/

# Run the CLI configuration
RUN /opt/jboss/wildfly/bin/jboss-cli.sh --file=/tmp/wildfly-setup.cli

# Add management user
RUN /opt/jboss/wildfly/bin/add-user.sh -u admin -p yourpassword -g admin

# Clean up the standalone_xml_history/current directory
RUN rm -rf /opt/jboss/wildfly/standalone/configuration/standalone_xml_history/current/*

# Expose WildFly ports
EXPOSE 8080 9990

# Start WildFly in standalone mode, binding to all interfaces
CMD ["bin/standalone.sh", "-b", "0.0.0.0", "-bmanagement", "0.0.0.0"]
