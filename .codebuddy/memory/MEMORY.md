# Long-term Memory

## Maven 学习项目
- Workspace: `/Users/jizhe/java/JavaTest/test`
- 实操项目: `hello-maven/`（坐标 `com.example:hello-maven:1.0-SNAPSHOT`）
- 文档目录: `src/javamd/Maven/`，编号 0~12 覆盖速查、环境、POM、生命周期、配置文件、概念分层、常用命令、私服认证、依赖机制、多模块、仓库、插件
- Java 版本: 通过 `<maven.compiler.release>` 控制，compiler plugin 用 `${maven.compiler.release}` 引用（避免写死被覆盖）
- 测试框架: JUnit 5（junit-jupiter + junit-bom dependencyManagement）
- 私服/镜像: 阿里云镜像在全局 `settings.xml`，本地仓库 `~/.m2/repository`

## Git / GitHub
- GitHub 账号: `@buzhidaoqu`
- 本地 SSH 公钥: `~/.ssh/id_rsa.pub` 已添加到 GitHub，SSH 连接 `ssh -T git@github.com` 验证成功
- HTTPS 凭据: macOS 钥匙串中存有 GitHub OAuth token（`gho_...` 开头），来自 GitHub Desktop/VS Code 自动授权
- 用户偏好: 已通过 SSH 方式配置 GitHub 认证
