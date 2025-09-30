FROM eclipse-temurin:21
WORKDIR /app

COPY target/credit-processing-*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
EXPOSE 8083