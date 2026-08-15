# Java 8 函数式核心（Lambda / Stream / Optional）

> 配套 `0. Java 后续学习路线.md` 第一阶段"常用核心类库"之后。你已学 Java 8 基础语法与集合框架，这三项是 Java 8 最重要的语法增强，**建议按顺序学**：先 Lambda（基础），再 Stream（实战），后 Optional（空值安全）。

---

## 文档导航

| 文档 | 讲什么 | 前置 |
| --- | --- | --- |
| [1. Lambda 表达式.md](./1.%20Lambda%20表达式.md) | 匿名函数、函数式接口、方法引用 | 接口、匿名内部类 |
| [2. Stream 流.md](./2.%20Stream%20流.md) | 集合的声明式链式处理 | Lambda、集合 |
| [3. Optional.md](./3.%20Optional.md) | 优雅处理 null、避免 NPE | Lambda、`map` 链式 |

---

## 一句话速记

- **Lambda**：`(参数) -> 表达式`，把方法当变量传。
- **Stream**：`集合.stream().filter().map().collect()`，一行处理集合。
- **Optional**：`Optional.ofNullable(x).map(...).orElse(默认)`，让空值无处藏身。

---

## 学习建议

1. 先读 `1. Lambda`，理解函数式接口与内置接口（`Predicate`/`Function`/`Consumer`）。
2. 再读 `2. Stream`，把以前写的 `for`+`if` 集合处理改写成 Stream，体会链式写法。
3. 最后读 `3. Optional`，在 Stream 的 `findFirst()` 返回值上练手。
4. 三者都熟了，Spring Boot、MyBatis 里的写法会非常顺。

> 注：你本机是 JDK 23，跑这些 Java 8 特性完全没问题。若在 Maven 项目里用，记得 `pom.xml` 设 `<maven.compiler.release>17</maven.compiler.release>` 或更高，否则旧编译目标不认部分语法。
