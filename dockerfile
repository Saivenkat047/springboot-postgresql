# Step 1: Use a base image with Java
FROM eclipse-temurin:17-jdk-alpine

# Step 2: Set working directory inside the container
WORKDIR /app

# Step 3: Copy the JAR file into the container
COPY target/*.jar app.jar

# Step 4: Expose port
EXPOSE 8080

# Step 5: Run the JAR
ENTRYPOINT ["java","-jar","app.jar"]
