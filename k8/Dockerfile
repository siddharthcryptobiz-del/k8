FROM openjdk:21-jdk-slim as builder
workdir /jashan/test
copy target/k8-0.0.1-SNAPSHOT.jar /jashan/test/k8-0.0.1-SNAPSHOT.jar
expose 8080
CMD ["java", "-jar", "/jashan/test/k8-0.0.1-SNAPSHOT.jar"]
