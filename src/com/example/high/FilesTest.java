package com.example.high;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.UserPrincipal;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Stream;

public class FilesTest {
    public static void main(String[] args) {
        try {
            FilesTest filesTest = new FilesTest();
            // filesTest.test1();
            // filesTest.test2();
            // filesTest.test3();
            // filesTest.test4();
            filesTest.test5();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // 文件读写
    public void test1() throws IOException {
        Path path = Path.of("src/static/files/readDemo.txt");
        // 读取文件所有行
        List<String> lines = Files.readAllLines(path);
        for (String line : lines) {
            System.out.println(line);
        }
        // 换行写入文件
        Files.writeString(path, "Hello World!\n", StandardOpenOption.APPEND);
    }

    // 文件复制/移动/删除
    public void test2() throws IOException {
        Path path = Path.of("src/static/files/readDemo.txt");
        // 复制文件
        Files.copy(path, Path.of("src/static/files/readDemo_copy.txt"));
        // 移动文件
        // Files.move(path, Path.of("src/static/files/readDemo_move.txt"));
        // 删除文件
        // Files.delete(path);
    }

    // 目录遍历
    public void test3() throws IOException {
        Path path = Path.of("src/static");
        // 遍历目录
        Files.list(path).forEach(System.out::println);

        // 递归遍历目录
        // Files.walk(path).forEach(System.out::println);

        // 创建单级目录
        Files.createDirectory(Path.of("src/static/newDir"));

        // 创建多级目录
        Files.createDirectories(Path.of("src/static/newDir/subDir"));
    }

    // 文件属性操作
    public void test4() throws IOException {
        Path path = Path.of("src/static/files/readDemo.txt");
        // 检查文件是否存在
        System.out.println(Files.exists(path));
        // 检查文件是否为目录
        System.out.println(Files.isDirectory(path));
        // 获取文件大小
        System.out.println(Files.size(path));
        // 获取文件最后修改时间 并转换为年-月-日 时:分:秒 格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String lastModifiedTime = Files.getLastModifiedTime(path)
                .toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime()
                .format(formatter);
        System.out.println(lastModifiedTime);
    }

    // 高级功能
    public void test5() throws IOException {
        Path path = Path.of("src/static");
        try (// 文件查找查找.txt文件
                Stream<Path> paths = Files.find(path, 1, (p, a) -> p.toString().endsWith(".txt"))) {
            paths.forEach(System.out::println);
        }

        // 临时文件操作

        // 创造临时目录
        Path tempDir = Files.createDirectories(path.resolve("temp"));
        System.out.println(tempDir);

        Path tempFile = Files.createTempFile(tempDir, "temp", ".txt");
        System.out.println(tempFile);
        // 删除临时文件
        // Files.delete(tempFile);

        // 文件属性视图
        // 获取文件所有者
        UserPrincipal owner = Files.getOwner(path);
        System.out.println(owner);

    }

}
