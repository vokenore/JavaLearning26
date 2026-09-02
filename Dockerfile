FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

FROM tomcat:10.1-jdk17
COPY --from=build /app/target/HW8.war /usr/local/tomcat/webapps/HW8.war
EXPOSE 8080
CMD ["catalina.sh", "run"]
