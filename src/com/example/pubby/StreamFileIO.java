package com.example.pubby;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.Scanner;

public class StreamFileIO {
    public static void main(String[] args) {
        try {
            StreamFileIO sfi = new StreamFileIO();
            sfi.test1();
            // sfi.test2();
            // sfi.test3();
            // sfi.test4();
            // sfi.test5();
            // sfi.test6();
            // sfi.test7("bin");
            // sfi.test8();
            // sfi.test9("src/static/files/readDemo.txt", "src/static/files/writeDemo.txt");
        } catch (Exception e) {
            // 顶层统一处理异常
        }
    }

    public void test1() throws IOException {
        String c;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("输入字符, 按下 'q' 键退出。");
        do {
            c = br.readLine();
            System.out.println(c);
        } while (!c.equals("q"));
    }

    public void test2() {
        String c;
        Scanner sc = new Scanner(System.in);
        System.out.println("输入字符, 按下 'q' 键退出。");
        do {
            c = sc.nextLine();
            System.out.println(c);
        } while (!c.equals("q"));
    }

    public void test3() {
        int b;
        b = 'A';
        System.out.write(b);
        System.out.write('\n');
    }

    public void test4() throws IOException {
        String sourceFile = "src/static/images/a.png";
        // File sourceFile2 = new File("src/static/test2.txt");
        String targetFile = "src/static/images/c.png";
        FileInputStream in = new FileInputStream(sourceFile);
        FileOutputStream out = new FileOutputStream(targetFile);
        byte[] buffer = new byte[1024];
        int len;
        long totalBytes = 0;
        // 循环读取，直到文件结束
        while ((len = in.read(buffer)) != -1) {
            System.out.println("读取到 " + len + " 字个字节");
            out.write(buffer, 0, len);
            totalBytes += len;
        }
        in.close();
        out.close();
        System.out.println("文件复制完成，总字节数: " + totalBytes);
    }

    // 字符流写入utf-8文件，追加内容
    public void test5() {

        try {
            byte[] bWrite = { 11, 21, 3, 40, 5 };
            OutputStream os = new FileOutputStream("src/static/writeDemo.txt");
            OutputStreamWriter writer = new OutputStreamWriter(os, "UTF-8");
            for (int x = 0; x < bWrite.length; x++) {
                writer.append(String.valueOf(bWrite[x]));
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // File
    public void test6() {
        String filePath = "src/static/files";
        File file = new File(filePath);
        // 现在创建目录
        boolean isSuccess = file.mkdirs();
        System.out.println(isSuccess);

    }

    // File读取目录 list
    public void test7(String filePath) {
        File file = new File(filePath);
        if (file.isDirectory()) {
            System.out.println("目录存在" + file.getPath());
            String[] files = file.list();
            for (int i = 0; i < files.length; i++) {
                File childFile = new File(filePath + "/" + files[i]);
                if (childFile.isDirectory()) {
                    System.out.println("子目录" + childFile.getPath());
                    test7(childFile.getPath());
                } else {
                    System.out.println("文件" + childFile.getPath());
                }
            }
        } else {
            System.out.println("目录不存在");
        }
    }

    public void test8() {
        String filePath = "bin";
        File file = new File(filePath);
        File[] files = file.listFiles();
        for (int i = 0; i < files.length; i++) {
            // System.out.println(files[i].getName());
            // System.out.println(files[i].getPath());
            System.out.println(files[i].getParent());
        }
    }

    // 字符流读取写入文件
    public void test9(String filePath, String targetPath) throws IOException {
        FileReader fr = new FileReader(filePath);
        FileWriter fw = new FileWriter(targetPath);
        char[] buffer = new char[1024];
        int len;
        while ((len = fr.read(buffer)) != -1) {
            fw.write(buffer, 0, len);
        }
        String content = "\nhello world ";
        fw.write(content);
        fr.close();
        fw.close();
    }
}
