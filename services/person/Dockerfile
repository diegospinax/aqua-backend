FROM eclipse-temurin:21-jdk-alpine-3.22 AS builder

WORKDIR /app

COPY /build.gradle /settings.gradle /gradlew ./
COPY /gradle ./gradle

RUN ./gradlew dependencies --no-daemon

COPY /src ./src

RUN ./gradlew clean build -x test

FROM gcr.io/distroless/java21-debian12

WORKDIR /app

COPY --from=builder /app/build/libs/person-0.0.1-SNAPSHOT.jar /person.jar

EXPOSE 8810

ENTRYPOINT ["java", "-jar", "/person.jar"]
