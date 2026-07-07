FROM openjdk:17

WORKDIR /app

COPY ./target/appointment-0.0.1-SNAPSHOT.jar /app/
COPY src/main/resources/application.yml /app/application.yml
COPY src/main/resources/application-dev.yml /app/application-dev.yml

CMD ["java", "-jar", "appointment-0.0.1-SNAPSHOT.jar", "--spring.config.location=application.yml"]
