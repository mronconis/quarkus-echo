## Stage 1: Build with Red Hat UBI + OpenJDK 17
FROM registry.access.redhat.com/ubi8/openjdk-17:1.20 AS builder

WORKDIR /build

COPY --chown=185 pom.xml .
RUN mvn dependency:go-offline -q

COPY --chown=185 src src
RUN mvn package -DskipTests -q

## Stage 2: Runtime with Red Hat UBI + OpenJDK 17 minimal
FROM registry.access.redhat.com/ubi8/openjdk-17-runtime:1.20

ENV LANGUAGE='en_US:en'
ENV JAVA_OPTS_APPEND="-Dquarkus.http.host=0.0.0.0 -Djava.util.logging.manager=org.jboss.logmanager.LogManager"
ENV JAVA_APP_JAR="/deployments/quarkus-run.jar"

COPY --from=builder --chown=185 /build/target/quarkus-app/ /deployments/

EXPOSE 8080
USER 185
