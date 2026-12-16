# ---------- Build stage ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /workspace

# Copy POMs first so dependency downloads are cached between builds
COPY pom.xml .
COPY cloud/pom.xml cloud/
COPY common-lib/pom.xml common-lib/
COPY services/pom.xml services/
COPY services/job-portal-user-services/job-portal-user-services/pom.xml services/job-portal-user-services/job-portal-user-services/
RUN mvn -B -q -pl services/job-portal-user-services/job-portal-user-services -am dependency:go-offline -DskipTests || true

# Copy sources and build the user-service (plus the common-lib it depends on)
COPY common-lib/src common-lib/src
COPY services/job-portal-user-services/job-portal-user-services/src services/job-portal-user-services/job-portal-user-services/src
RUN mvn -B -pl services/job-portal-user-services/job-portal-user-services -am clean package -DskipTests \
 && cp services/job-portal-user-services/job-portal-user-services/target/job-portal-user-services-*.jar /workspace/app.jar

# ---------- Runtime stage ----------
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

RUN addgroup -S app && adduser -S app -G app
COPY --from=build /workspace/app.jar app.jar
USER app

# Keep the heap inside small containers (e.g. Render free tier = 512 MB)
ENV JAVA_OPTS="-XX:MaxRAMPercentage=70 -XX:+UseSerialGC -Xss512k"
ENV PORT=5001
EXPOSE 5001

ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS -jar /app/app.jar"]
