# syntax=docker/dockerfile:1

FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app

COPY *.java ./
RUN mkdir -p out && javac -encoding UTF-8 -d out *.java

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build /app/out ./out
COPY web ./web

EXPOSE 8080

CMD ["java", "-cp", "out", "WebServer"]
