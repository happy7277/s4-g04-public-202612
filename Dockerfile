FROM eclipse-temurin:17-jre
WORKDIR /app
COPY demo-app/target/s4-pipeline-demo.jar /app/app.jar
USER 10001:10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
