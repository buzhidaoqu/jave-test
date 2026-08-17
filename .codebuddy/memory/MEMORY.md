# Long-term Memory

## Maven 学习项目
- Workspace: `/Users/jizhe/java/JavaTest/test`
- 实操项目: `hello-maven/` 已改造为**多模块**：父 `hello-maven`(packaging=pom, 聚合+dependencyManagement/pluginManagement) + 子 `hello-common`(公共工具 GreetUtils, 引 guava) + 子 `hello-web`(入口 App + 单测 AppTest, 依赖 hello-common, 含资源过滤)
- 文档目录: `src/javamd/Maven/`，编号 0~18 覆盖速查、环境、第一个项目、POM、生命周期、构建配置、概念分层、常用命令、私服认证、依赖机制、多模块、仓库、插件、项目模板、项目文档、快照、自动化构建、自动化部署、Web 应用
- Java 版本: 通过 `<maven.compiler.release>` 控制，compiler plugin 用 `${maven.compiler.release}` 引用（避免写死被覆盖）
- 测试框架: JUnit 5（junit-jupiter + junit-bom dependencyManagement）
- 私服/镜像: 阿里云镜像在全局 `settings.xml`，本地仓库 `~/.m2/repository`

## Git / GitHub
- GitHub 账号: `@buzhidaoqu`
- 本地 SSH 公钥: `~/.ssh/id_rsa.pub` 已添加到 GitHub，SSH 连接 `ssh -T git@github.com` 验证成功
- HTTPS 凭据: macOS 钥匙串中存有 GitHub OAuth token（`gho_...` 开头），来自 GitHub Desktop/VS Code 自动授权
- 用户偏好: 已通过 SSH 方式配置 GitHub 认证
