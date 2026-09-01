# Long-term Memory

## Maven 学习项目
- Workspace: `/Users/jizhe/java/JavaTest/test`
- 实操项目: `hello-maven/` 已改造为**多模块**：父 `hello-maven`(packaging=pom, 聚合+dependencyManagement/pluginManagement) + 子 `hello-common`(公共工具 GreetUtils, 引 guava) + 子 `hello-web`(入口 App + 单测 AppTest, 依赖 hello-common, 含资源过滤)
- 文档目录: `src/javamd/Maven/`，编号 0~18 覆盖速查、环境、第一个项目、POM、生命周期、构建配置、概念分层、常用命令、私服认证、依赖机制、多模块、仓库、插件、项目模板、项目文档、快照、自动化构建、自动化部署、Web 应用
- Java 版本: 通过 `<maven.compiler.release>` 控制，compiler plugin 用 `${maven.compiler.release}` 引用（避免写死被覆盖）
- 测试框架: JUnit 5（junit-jupiter + junit-bom dependencyManagement）
- 私服/镜像: 阿里云镜像在全局 `settings.xml`，本地仓库 `~/.m2/repository`

## 项目：spring-mybatis-plus（部署练习）
- 端口 `9000`；库 `jizhe`；运行用户 `deploy`；服务器 `39.106.124.63`
- 多环境：`application-dev.yml`(本地 Mac) / `application-prod.yml`(systemd 服务器, url 用 localhost) / `application-docker.yml`(Docker, url 用 compose 服务名 `mysql`)
- 部署双轨：systemd 与 Docker 两套**并存互不干扰**，切换靠 `SPRING_PROFILES_ACTIVE`（prod / docker）
- OSS 密钥用 `${OSS_KEY_ID}`、`${OSS_KEY_SECRET}` 占位符注入，不写进仓库

## 文档编写约定
- `src/javamd/` 下所有 md 文档开头必须有 `## 目录` + GitHub 风格锚点链接（用户明确要求，2026-08-30 起）

## Git / GitHub
- GitHub 账号: `@buzhidaoqu`
- 本地 SSH 公钥: `~/.ssh/id_rsa.pub` 已添加到 GitHub，SSH 连接 `ssh -T git@github.com` 验证成功
- HTTPS 凭据: macOS 钥匙串中存有 GitHub OAuth token（`gho_...` 开头），来自 GitHub Desktop/VS Code 自动授权
- 用户偏好: 已通过 SSH 方式配置 GitHub 认证
