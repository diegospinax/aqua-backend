FROM eclipse-temurin:21-jdk-alpine-3.22 AS builder

WORKDIR /app

COPY /build.gradle /settings.gradle /gradlew ./
COPY /gradle ./gradle

RUN ./gradlew dependencies --no-daemon

COPY /src ./src

RUN ./gradlew clean build

FROM gcr.io/distroless/java21-debian12

COPY --from=builder /app/build/libs/config-server-0.0.1-SNAPSHOT.jar /config-server.jar

EXPOSE 8888

ENTRYPOINT ["java", "-jar", "/config-server.jar"]
