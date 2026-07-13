package com.plj.Files;

import java.io.File;

public class FileTest {
    public static void main(String[] args) {
        /*
         * java.io.File：只代表路径，不负责读写内容
         * 常用：创建、删除、判断、遍历目录
         */
        File file = new File("src/static/test.txt");
        System.out.println("文件是否存在：" + file.exists()); // 文件是否存在
        System.out.println("是否是文件：" + file.isFile()); // 是否是文件
        System.out.println("是否是文件夹：" + file.isDirectory()); // 是否是文件夹
        System.out.println("文件名：" + file.getName()); // 文件名
        System.out.println("路径：" + file.getPath()); // 路径
        System.out.println("文件大小：" + file.length()); // 文件大小(字节)
    }
}
