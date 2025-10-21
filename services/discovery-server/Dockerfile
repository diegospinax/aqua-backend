FROM eclipse-temurin:21-jdk-alpine-3.22 AS builder

WORKDIR /app

COPY /build.gradle /settings.gradle /gradlew ./
COPY /gradle ./gradle

RUN ./gradlew dependencies --no-daemon

COPY /src ./src

RUN ./gradlew clean build -x test

FROM eclipse-temurin:21-jre-alpine-3.22

WORKDIR /app

COPY --from=builder /app/build/libs/discovery-server-0.0.1-SNAPSHOT.jar /discovery-server.jar

RUN apk add --no-cache curl

EXPOSE 8761

ENTRYPOINT ["java", "-jar", "/discovery-server.jar"]
