# 构建阶段
FROM maven:3.9.6-eclipse-temurin-21-alpine AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn package -DskipTests

# 运行阶段
# 运行阶段
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build /app/target/AI-code-helper-0.0.1-SNAPSHOT.jar ./app.jar

# 复制资源目录到容器文件系统
COPY src/main/resources/doc ./src/main/resources/doc

CMD ["java", "-jar", "app.jar"]
