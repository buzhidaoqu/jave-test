# 基础镜像：JDK 17，和项目对齐
FROM openjdk:17-jdk-slim

# 工作目录
WORKDIR /app

# 把打好的 jar 拷进去（先 mvn package 得到 target/spring-mybatis-plus-1.0-SNAPSHOT.jar）
# 重命名为 app.jar 方便下面引用
COPY target/spring-mybatis-plus-1.0-SNAPSHOT.jar app.jar

# 暴露端口（和 application.yml 的 server.port=9000 一致）
EXPOSE 9000

# 启动命令
ENTRYPOINT ["java", "-jar", "app.jar"]
