# 基础镜像：JDK 17，和项目对齐
FROM openjdk:17-jdk-slim

# 工作目录
WORKDIR /app

# 把打好的 jar 拷进去
# ⚠️ 注意：部署时 CI 已把 target/spring-mybatis-plus-1.0-SNAPSHOT.jar
#    重命名为 app.jar 放到 /opt/app/ 根目录，所以服务器构建时这里必须写 app.jar。
#    若写成 COPY target/...jar，服务器 /opt/app 下没有 target/ 会构建失败
#    （现象：容器一直没被重建，跑的还是旧 jar）。
COPY app.jar app.jar

# 暴露端口（和 application.yml 的 server.port=9000 一致）
EXPOSE 9000

# 启动命令
ENTRYPOINT ["java", "-jar", "app.jar"]
