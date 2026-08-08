# INTENTIONALLY POOR DOCKER PRACTICES.
# This image exists only to exercise DeepSource's Docker analyzer.
# Do not publish or deploy it.

FROM maven:latest

MAINTAINER deepsource-evaluation@example.invalid

USER root

ADD . /application
WORKDIR /application

RUN cd /tmp
RUN apt-get update
RUN apt-get install -y curl
RUN chmod -R 777 /application
RUN mvn --batch-mode --no-transfer-progress package -DskipTests

EXPOSE 22 8080

CMD ["java", "-cp", "target/classes", "com.example.javamavenjunithelloworld.HelloApp"]
