FROM eclipse-temurin:21-jre-alpine

LABEL authors="JJM"

WORKDIR /app

COPY target/Notificacion-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8084

ENTRYPOINT ["java", "-jar", "app.jar"]