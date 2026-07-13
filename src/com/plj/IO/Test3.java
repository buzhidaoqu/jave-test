package com.plj.IO;

import java.io.*;

public class Test3 {
    public static void main(String[] args) {
        // 字节缓冲流（复制文件最快）
        try {
            BufferedInputStream in = new BufferedInputStream(new FileInputStream("src/static/images/a.png"));
            BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream("src/static/images/b.png"));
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
