package com.plj.Files;

import java.io.File;
import java.io.IOException;

public class FileTest2 {
    public static void main(String[] args) {
        // 示例1：创建文件夹
        System.out.println("=== 示例1：创建文件夹 ===");
        File folder = new File("testFolder");
        boolean folderCreated = folder.mkdir();
        System.out.println("创建单级文件夹：" + folderCreated);
        // 示例2：创建多级文件夹
        System.out.println("\n=== 示例2：创建多级文件夹 ===");
        File multiFolder = new File("parent/child/grandchild");
        boolean multiCreated = multiFolder.mkdirs();
        System.out.println("创建多级文件夹：" + multiCreated);

        // 示例3：创建文件
        System.out.println("\n=== 示例3：创建文件 ===");
        File file = new File("testFolder/testFile.txt");
        try {
            // 确保父目录存在
            file.getParentFile().mkdirs();
            boolean fileCreated = file.createNewFile();
            System.out.println("创建文件：" + fileCreated);
        } catch (IOException e) {
            System.out.println("文件创建失败：" + e.getMessage());
        }
        // 创建空文件
        System.out.println("\n=== 示例6：创建空文件 ===");
        File emptyFile = new File("testFolder/emptyFile.txt");
        try {
            // 确保父目录存在
            emptyFile.getParentFile().mkdirs();
            emptyFile.createNewFile();
            System.out.println("创建空文件：" + emptyFile.exists());
        } catch (IOException e) {
            System.out.println("空文件创建失败：" + e.getMessage());
        }

        // 示例4：文件/文件夹属性检查
        System.out.println("\n=== 示例4：文件/文件夹属性检查 ===");
        System.out.println("文件夹是否存在：" + folder.exists());
        System.out.println("文件夹是否是目录：" + folder.isDirectory());
        System.out.println("文件是否存在：" + file.exists());
        System.out.println("文件是否是文件：" + file.isFile());
        System.out.println("文件路径：" + file.getPath());
        System.out.println("文件绝对路径：" + file.getAbsolutePath());
        System.out.println("文件名：" + file.getName());

        // 示例5：列出目录内容
        System.out.println("\n=== 示例5：列出目录内容 ===");
        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles();
            if (files != null) {
                System.out.println("testFolder目录中的文件：");
                for (File f : files) {
                    System.out.println("- " + f.getName() + (f.isDirectory() ? " (目录)" : " (文件)"));
                }
            }
        }

        // 示例6：删除文件和文件夹
        // // 先删除文件
        boolean fileDeleted = file.delete();
        System.out.println("删除文件：" + fileDeleted);
        // 再删除空文件
        boolean emptyFileDeleted = emptyFile.delete();
        System.out.println("删除空文件：" + emptyFileDeleted);
        // 再删除文件夹
        boolean folderDeleted = folder.delete();
        System.out.println("删除文件夹：" + folderDeleted);

        // 清理多级文件夹（注意：需要从最内层开始删除）
        File grandchild = new File("parent/child/grandchild");
        File child = new File("parent/child");
        File parent = new File("parent");

        grandchild.delete();
        child.delete();
        parent.delete();

        System.out.println("\n操作完成！");
    }
}
