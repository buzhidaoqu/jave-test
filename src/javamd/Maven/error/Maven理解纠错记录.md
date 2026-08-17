# Maven 理解纠错记录

> 记录学习 Maven 过程中理解不准确 / 需要修正的地方，避免反复踩坑。
> 对应主文档：`3. Maven POM.md`、`6. Maven 概念分层详解.md`、`10. Maven 多模块项目.md`。

---

## 目录

- [纠错 1：plugins 不只用于打包](#纠错-1plugins-不只用于打包原理解第-7-条)
- [纠错 2：parent 继承 自动继承所有依赖](#纠错-2parent-继承--自动继承所有依赖原理解第-9-条)
- [纠错 3：resources 不只是定义变量文件位置](#纠错-3resources-不只是定义变量文件位置原理解第-11-条)
- [纠错 4：子模块引用其他模块 不等于 继承父类的依赖](#纠错-4子模块引用其他模块-不等于-继承父类的依赖hello-web-引用-hello-common)
- [纠错 5：依赖其他模块 不等于 引入它的所有 dependency 声明（传递依赖）](#纠错-5依赖其他模块-不等于-引入它的所有-dependency-声明传递依赖)
- [纠错 6：只配了 3 个插件 不等于 有些生命周期阶段执行不到](#纠错-6只配了-3-个插件-不等于-有些生命周期阶段执行不到)
- [纠错 7：自定义插件配置 不等于 自己写插件；goal 是什么](#纠错-7自定义插件配置-不等于-自己写插件goal-是什么)
- [已确认正确的理解](#已确认正确的理解留底避免再纠结)

> 锚点说明：GitHub 风格会剥离标题中的 `≠`、`:`、`（）`、`""`、`；` 等符号，目录里的锚点已按"去符号 + 空格转 `-`"规则生成，可正常跳转。

---

## 纠错 1：plugins 不只用于打包（原理解第 7 条）

**原理解**：plugins 主要用于打包。

**修正**：插件绑定到 Maven 生命周期的**各个阶段**，打包只是其中之一：
- `clean` 阶段 → maven-clean-plugin
- `compile` 阶段 → maven-compiler-plugin（编译）
- `test` 阶段 → maven-surefire-plugin（跑单元测试）
- `package` 阶段 → maven-jar-plugin（打包成 jar）
- `install` 阶段 → maven-install-plugin

准确说法：**plugins 在生命周期各阶段执行具体任务，打包只是其中之一。**

---

## 纠错 2：parent 继承 ≠ 自动继承所有依赖（原理解第 9 条）

**原理解**：parent 模块继承，可继承使用父模块的依赖、插件。

**修正**：`<parent>` 继承的粒度不同，容易混淆两类：
- 父 pom 普通 `<dependencies>` 里直接写的依赖 → 子模块**全部自动继承**（不能挑，都会继承）。
- 父 pom `<dependencyManagement>` 里声明的依赖 → **不会自动引入**，子模块仍需在自己 `<dependencies>` 里写一次（但不写 version）。
- 插件同理：`<pluginManagement>` 里的不会自动生效，子模块要在 `<build><plugins>` 里引用一次才真正运行。

准确说法：**parent 继承父 pom 的 properties、版本管理规则、插件配置；父普通 `<dependencies>` 的依赖会自动继承，但 `dependencyManagement`/`pluginManagement` 里声明的需子模块显式引用才生效。**

> 记忆口诀：Management 系列"只管版本、不引入"，要真正用还得在子模块写一遍。

---

## 纠错 3：resources 不只是"定义变量文件位置"（原理解第 11 条）

**原理解**：resources 定义变量文件位置。

**修正**：`<resources>` 定义的是**资源目录及其处理规则**，包含：
- `<directory>`：资源目录（如 `src/main/resources`）
- `<filtering>`：是否开启资源过滤（true 时把 `${...}` 替换成 pom 属性值）
- `<includes>/<excludes>`：包含/排除哪些文件
- `<targetPath>`：复制到 jar 里的目标路径

真正"把变量填进文件"的是**资源过滤机制**：源文件里写 `${db.url}` 占位符，打包时 Maven 替换为 pom 属性值。

准确说法：**resources 定义资源目录及处理规则（是否开启过滤等），配合 `${...}` 占位符把 pom 属性填进资源文件。**

---

## 纠错 4：子模块引用其他模块 不等于 继承父类的依赖（hello-web 引用 hello-common）

**原理解 / 疑惑**：`hello-web` 里写 `<dependency> com.example:hello-common` 是"继承父类的所有依赖"吗？

**修正**：**不是继承，是 `hello-web` 自己显式声明的一条依赖。**
- 这一段是 `hello-web` 在自己 `<dependencies>` 里写的，意思是「我要用同项目的 `hello-common` 模块」。
- `hello-web` 想用 `hello-common` 的方法，必须自己写这一条，不写就编译报错。
- 你的父 pom `hello-maven` 里**没有任何普通 `<dependencies>`**（所有依赖都在 `dependencyManagement` 中），所以**父 pom 没有任何依赖会自动继承给子模块**。
- 各子模块用到的依赖（guava、junit、hello-common）都是**各自自己写 `<dependency>`** 引入的，version 由父 pom 统一管理所以不用写。

准确说法：**模块间用 `<dependency>` 互相引用是"依赖"，不是"继承"；父 pom 只管版本，实际依赖每个模块都得自己声明。**

---

## 纠错 5：依赖其他模块 不等于 引入它的所有 dependency 声明（传递依赖）

**原理解 / 疑惑**：`hello-web` 写 `<dependency> com.example:hello-common`，是不是"引入了 hello-common 的所有 dependency"？

**修正**：**不是引入它的 dependency 声明，也不是复制它的 `<dependency>` 标签。** 准确理解是：
- 这段代码让 `hello-web` **依赖 `hello-common` 模块本身**（它的编译产物 jar），把它的 class 加到 classpath，所以能调用 `GreetUtils` 等方法。
- `hello-common` 自己的依赖（如 guava）**是否会带给 `hello-web`，取决于 scope**，这叫**传递依赖（transitive dependency）**：
  - `compile`（默认）→ ✅ 会传递，`hello-web` 不用再写也能用 guava
  - `test` → ❌ 不传递
  - `provided` / `runtime` → 按规则，通常不传递或仅运行时
- 传递依赖是 Maven 在**解析依赖树时自动拉入**的，不是把声明复制进 hello-web 的 pom。可用 `mvn dependency:tree -pl hello-web` 看到 guava 作为 hello-common 的子节点出现。

准确说法：**依赖其他模块 = 引入该模块本身 + 其 compile 范围的依赖作为传递依赖自动带过来（有条件、运行时解析，不是声明复制）。**

---

## 纠错 6：只配了 3 个插件 不等于 有些生命周期阶段执行不到

**原理解 / 疑惑**：pom.xml 里只配了 compiler / surefire / resources 这 3 个插件，但 Maven 生命周期有 7 个阶段（clean/compile/test/package/install/deploy 等），是不是有些阶段执行不到？

**修正**：**不会执行不到。混淆了"生命周期阶段"和"插件"两件事：**
- **生命周期阶段（phase）** 是固定的流程节点（如 clean、compile、test、package、install、deploy），它们一定存在、一定会按顺序经过。
- **插件（plugin）** 是干活的，插件里的 **goal** 通过配置**绑定**到某个阶段；阶段本身不依赖你配插件。
- 很多阶段有 **Maven 内置默认绑定（default lifecycle bindings）**：即使 pom 里一个插件都不写，这些阶段也会用内置默认插件自动执行。

对照（jar 项目常见默认绑定）：
| 阶段 | 默认内置插件 goal | 你在 pom 显式配了吗 |
| --- | --- | --- |
| clean | maven-clean-plugin:clean | 没配（内置默认） |
| compile | maven-compiler-plugin:compile | ✅ 显式配了（带 release=17） |
| test | maven-surefire-plugin:test | ✅ 显式配了 |
| package | maven-jar-plugin:jar | 没配（内置默认打 jar） |
| install | maven-install-plugin:install | 没配（内置默认） |
| deploy | maven-deploy-plugin:deploy | 没配（内置默认） |

- 你配的那 3 个插件，只是把对应节点**显式化并加了配置**（compiler 指定 release=17、resources 指定 UTF-8 编码）。
- 没配的 clean / jar / install / deploy 由 Maven 用**默认版本 + 默认配置**自动执行。验证：之前 `mvn clean install` 日志里出现过你没写的 `clean:3.2.0:clean`、`jar:3.4.1:jar`、`install:3.1.2:install`，正是内置默认插件在干活。
- 所以**所有阶段都能正常执行，不存在"执行不到"**。

准确说法：**生命周期阶段是必经过的节点，插件是在节点上干活的工具；只配部分插件只是定制了部分节点，其余节点由 Maven 内置默认插件兜底。**

---

## 纠错 7：自定义插件配置 不等于 自己写插件；goal 是什么

**原理解 / 疑惑**："自定义插件配置"是什么？是得自己写个插件吗？还有"目标（goal）"是什么？

**修正**：

### 1. "自定义插件配置"通常指两种事，别混淆

**① 给 Maven 自带插件加 `<configuration>`（最常见，日常 90% 场景）**
就是选一个已有插件，在 `<configuration>` 里写参数改变它的行为，例如你 pom 里：
```xml
<plugin>
    <artifactId>maven-compiler-plugin</artifactId>
    <configuration>
        <release>${maven.compiler.release}</release>   <!-- 自定义：按 Java 17 编译 -->
    </configuration>
</plugin>
```
作用：不改插件代码，只调参数让它适配你的项目（指定 Java 版本、UTF-8 编码、跳过测试等）。

**② 自己开发一个 Maven 插件（真正"自定义"的插件）**
写一个打包成 `maven-plugin` 的新项目，定义自己的 goal，别的项目的 pom 引用它。只有现有插件都满足不了某种重复性需求时才用（如自动注入构建信息、自动打 tag）。**初学者基本用不到。**

### 2. 什么是 goal（目标）

- **goal 是插件里一个具体可执行的任务，是 Maven 干活的最小单位。**
- 层级关系：**插件 plugin** 包含多个 **goal**；**阶段 phase** 是生命周期节点，通过"绑定"让某 goal 在此时执行。
- 写法：`插件artifactId:goal`，如 `maven-compiler-plugin:compile`、`maven-surefire-plugin:test`、`maven-jar-plugin:jar`。
- 两种触发方式：
  1. **绑定到阶段**（常规）：`mvn package` 会执行绑定在 package 阶段的 `jar:jar`。
  2. **直接调用 goal**：`mvn compiler:compile` 只跑这一个目标，不走完整生命周期。
- 一个阶段可绑多个 goal；一个 goal 也可不绑任何阶段（只能手动 `mvn 插件:goal` 调用）。在 `<plugin>` 里写 `<executions>` 把它绑到某阶段就"自动跑"，不写绑定就只是"声明可用"。

准确说法：**"自定义插件配置"大多是给自带插件加 `<configuration>` 参数（不是自己写插件）；goal 是插件内的具体任务，phase 是节点，goal 通过绑定在 phase 上被执行。**

---

## 已确认正确的理解（留底，避免再纠结）

1. 项目坐标 = groupId + artifactId + version（一个项目可由多个模块组成，每个模块各有一个 artifactId）。
2. 可用 `<modules>` 聚合分模块（配合子模块 `<parent>` 继承）。
3. `<properties>` 存储变量，供 `${...}` 使用。
4. `<dependencyManagement>` 统一管理依赖版本，子模块引用时不写 version。
5. `<dependencies>/<dependency>` 声明实际依赖。
6. `<build>` 用于构建，主要靠 `<plugins>`。
7. `<profiles>` 区分环境，不同环境可有不同的变量、依赖、插件。
8. 子模块通过 `<dependency>` + groupId/artifactId 引用同项目其他模块（这是"依赖"，不是"继承"）。

---

_记录时间：2026-08-17_
