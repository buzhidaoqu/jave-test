# Java 字节流、字符流与 File 类应用场景

## 一、核心区别

| 类别        | 操作单位      | 适用场景       | 核心类                                |
| ----------- | ------------- | -------------- | ------------------------------------- |
| **字节流**  | 字节 (`byte`) | 二进制文件处理 | `FileInputStream`, `FileOutputStream` |
| **字符流**  | 字符 (`char`) | 文本文件处理   | `FileReader`, `FileWriter`            |
| **File 类** | 文件/目录     | 文件系统操作   | `java.io.File`                        |

---

## 二、详细说明

### 1. 字节流（Byte Streams）

**应用场景**：

- 处理**二进制文件**（图片、音频、视频、可执行文件等）
- 网络传输（数据以字节形式传输）
- 需要精确控制字节级别的操作
- 文件复制（保持原始数据完整性）

**示例代码**：

```java
// 复制图片（二进制文件）
try (FileInputStream in = new FileInputStream("input.png");
     FileOutputStream out = new FileOutputStream("output.png")) {
    byte[] buffer = new byte[1024];
    int len;
    while ((len = in.read(buffer)) != -1) {
        out.write(buffer, 0, len);
    }
} catch (IOException e) {
    e.printStackTrace();
}
```

**特点**：

- 直接操作原始字节
- 不处理字符编码
- 适合非文本数据

---

### 2. 字符流（Character Streams）

**应用场景**：

- 处理**文本文件**（.txt, .java, .xml, .json 等）
- 需要处理字符编码（如 UTF-8, GBK）
- 读取/写入人类可读的文本内容
- 需要按行读取或写入文本

**示例代码**：

```java
// 读取文本文件
try (BufferedReader reader = new BufferedReader(new FileReader("input.txt"))) {
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line);
    }
} catch (IOException e) {
    e.printStackTrace();
}
```

**特点**：

- 自动处理字符编码转换
- 按字符或行操作
- 适合文本数据

---

### 3. File 类

**应用场景**：

- **文件/目录的存在性检查**
- **创建/删除目录**
- **获取文件属性**（大小、修改时间等）
- **遍历目录结构**
- **文件重命名**

**示例代码**：

```java
File file = new File("src/static/files");

// 创建目录
if (!file.exists()) {
    file.mkdirs();
}

// 获取文件信息
System.out.println("文件大小: " + file.length());
System.out.println("是否是目录: " + file.isDirectory());
System.out.println("最后修改时间: " + new Date(file.lastModified()));
```

**特点**：

- 不处理文件内容
- 只操作文件系统元数据
- 提供文件系统级别的操作

---

## 三、何时使用哪种方式

```
┌─────────────────────────────────────────────────────────────┐
│                    文件操作决策树                          │
├─────────────────────────────────────────────────────────────┤
│  需要操作文件内容？                                        │
│      ├─ 是 → 文件类型？                                   │
│      │     ├─ 二进制文件（图片/音频/视频）→ 字节流         │
│      │     └─ 文本文件（.txt/.java）→ 字符流               │
│      └─ 否 → 需要操作文件系统？                            │
│            └─ 是 → File 类（创建/删除/检查）              │
└─────────────────────────────────────────────────────────────┘
```

---

## 四、常见组合用法

```java
// 检查目录是否存在，不存在则创建
File dir = new File("src/static/files");
if (!dir.exists()) {
    dir.mkdirs();
}

// 在目录中创建文本文件
try (PrintWriter writer = new PrintWriter("src/static/files/output.txt")) {
    writer.println("Hello, World!");
} catch (FileNotFoundException e) {
    e.printStackTrace();
}

// 在目录中复制二进制文件
try (FileInputStream in = new FileInputStream("input.png");
     FileOutputStream out = new FileOutputStream("src/static/files/output.png")) {
    byte[] buffer = new byte[4096];
    int len;
    while ((len = in.read(buffer)) != -1) {
        out.write(buffer, 0, len);
    }
} catch (IOException e) {
    e.printStackTrace();
}
```

---

## 五、总结

| 操作需求                  | 推荐工具        | 说明                               |
| ------------------------- | --------------- | ---------------------------------- |
| 读取/写入图片、音频、视频 | **字节流**      | 保持二进制数据完整性               |
| 读取/写入文本文件         | **字符流**      | 自动处理字符编码                   |
| 创建目录、检查文件存在性  | **File 类**     | 文件系统级别操作                   |
| 大文本文件高效读写        | **缓冲字符流**  | 使用 BufferedReader/BufferedWriter |
| 格式化文本输出            | **PrintWriter** | 支持 print/println 方法            |
| 文件复制（通用）          | **字节流**      | 适用于任何类型文件                 |

---

## 六、最佳实践

1. **使用 try-with-resources**：自动关闭资源，避免资源泄漏
2. **指定字符编码**：推荐使用 UTF-8
3. **缓冲区大小**：通常使用 1024 或 4096 字节
4. **异常处理**：必须处理 IOException
5. **File 类配合流使用**：先检查文件/目录状态，再进行读写操作
