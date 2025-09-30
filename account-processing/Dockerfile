FROM eclipse-temurin:21
WORKDIR /app

COPY target/account-processing-*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
EXPOSE 8081