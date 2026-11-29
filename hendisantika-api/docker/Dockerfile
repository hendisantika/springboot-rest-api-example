FROM eclipse-temurin:25-jre
LABEL maintainer="Hendi Santika <hendisantika@gmail.com>"
VOLUME /tmp
COPY hendisantika-api-0.0.1-SNAPSHOT.jar /api_app.jar
ENTRYPOINT ["java","-Djava.security.egd=file:/dev/./urandom","-jar","/api_app.jar"]
