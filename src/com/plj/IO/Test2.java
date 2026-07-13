package com.plj.IO;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Test2 {
    public static void main(String[] args) {
        // 字符流常用方法（文本专用）
        try {
            FileReader in = new FileReader("src/static/test1.txt");
            FileWriter out = new FileWriter("src/static/test2.txt");
            int len;
            while ((len = in.read()) != -1) {
                out.write(len);
            }
            in.close();
            out.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
