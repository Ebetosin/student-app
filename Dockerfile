#FROM openjdk:27-ea-trixie
#ADD target/rest-demo.jar rest-demo.jar
#EXPOSE 8080
#ENTRYPOINT ["java","-jar","app.jar"]
## WORKDIR /rest-demo

FROM openjdk:27-ea-trixie

#WORKDIR /app

COPY target/student-app.jar student-app.jar

EXPOSE 8091

ENTRYPOINT ["java", "-jar", "student-app.jar"]


