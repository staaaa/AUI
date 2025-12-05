# 1. GET MAVEN IMAGE
FROM maven:3.9-eclipse-temurin-21 AS builder

# 2. CREATE WORKDIR
WORKDIR /gateway-service

# 3. COPY POM.XML
COPY pom.xml .

# 4. INSTALL DEPENDENCIES
# RUN mvn dependency:go-offline

# 5. COPY SOURCE CODE
COPY src ./src

# 5. BUILD APP
RUN mvn clean package -DskipTests

# 6. GET JDK IMAGE
FROM eclipse-temurin:21-jre

# 7. CREATE WORKDIR
WORKDIR /gateway-service

# 8. COPY .jar FROM BUILDER TO WORKDIR
COPY --from=builder /gateway-service/target/*jar app.jar

# 9. EXPOSE PORT
EXPOSE 8081

# 10. START APPLICATION
ENTRYPOINT ["java", "-jar", "app.jar"]
