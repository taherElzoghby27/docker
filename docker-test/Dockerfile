FROM eclipse-temurin:21

WORKDIR /app

COPY target/docker-test-0.0.1-SNAPSHOT.jar .

EXPOSE 8080

ENTRYPOINT ["java","-jar","docker-test-0.0.1-SNAPSHOT.jar"]

##

#FROM maven:3.9-eclipse-temurin-21 AS build
#COPY . .
#RUN mvn clean package
#
#FROM eclipse-temurin:21-jre
#
#COPY --from=build target/docker-test-0.0.1-SNAPSHOT.jar docker-test-0.0.1-SNAPSHOT.jar
#
#ENTRYPOINT ["java","-jar","/docker-test-0.0.1-SNAPSHOT.jar"]
#
#HEALTHCHECK --interval=30s --timeout=3s --retries=3 CMD curl -f http://localhost:8080/actuator/health || exit 1

##

## Use minimal base image
#FROM eclipse-temurin:17-jre-alpine
## Create non-root user
#RUN addgroup -S taher_group && adduser -S taher_user -G taher_group
## Set working directory
#WORKDIR /app
## Copy application jar
#COPY target/docker-test-0.0.1-SNAPSHOT.jar docker-test-0.0.1-SNAPSHOT.jar
## Change ownership so non-root can access it
#RUN chown -R taher_user:taher_group /app
## Switch to non-root
#USER taher_user
## Expose port
#EXPOSE 8080
## Start app
#ENTRYPOINT ["java","-jar","/docker-test-0.0.1-SNAPSHOT.jar"]






























