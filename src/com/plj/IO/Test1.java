package com.plj.IO;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Test1 {
    public static void main(String[] args) {
        // 字节流（读写任意文件）
        String sourceFile = "src/static/images/a.png";
        String targetFile = "src/static/images/b.png";

        System.out.println("开始复制文件: " + sourceFile + " -> " + targetFile);

        // 使用try-with-resources语句，自动关闭资源
        try (FileInputStream in = new FileInputStream(sourceFile);
                FileOutputStream out = new FileOutputStream(targetFile)) {

            byte[] buffer = new byte[1024];
            int len;
            long totalBytes = 0;

            // 循环读取，直到文件结束
            while ((len = in.read(buffer)) != -1) {
                // 打印读取的字节数
                System.out.println("读取到 " + len + " 字个字节");
                out.write(buffer, 0, len);
                totalBytes += len;
            }

            System.out.println("文件复制完成，总字节数: " + totalBytes);

        } catch (Exception e) {
            System.out.println("文件复制失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
