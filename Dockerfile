# 使用官方的 OpenJDK 作為基礎映像
FROM openjdk:17-jdk-slim

# 設定工作目錄
WORKDIR /app

# 從 target 目錄將 jar 包複製到容器中
COPY target/boss_BI_React_React-1-0.0.1-SNAPSHOT.jar boss_bi.jar

# 啟動應用程式
CMD ["java", "-jar", "boss_bi.jar"]
