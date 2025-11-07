# 使用官方的 OpenJDK 作為基礎映像
FROM mcr.microsoft.com/openjdk/jdk:17-ubuntu
# 或
# FROM mcr.microsoft.com/openjdk/jdk:17-ubuntu
# 設定工作目錄
WORKDIR /app

# 複製 jar 檔
COPY target/boss_BI_React_React-1-0.0.1-SNAPSHOT.jar boss_bi.jar

ENTRYPOINT ["java", "-jar", "boss_bi.jar"]
