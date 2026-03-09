#FROM openjdk:22-jdk
FROM amazoncorretto:21-alpine-jdk
ADD target/Ecom.jar Ecom.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/Ecom.jar"]