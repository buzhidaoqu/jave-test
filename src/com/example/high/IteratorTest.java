package com.example.high;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorTest {
    public static void main(String[] args) {
        IteratorTest iteratorTest = new IteratorTest();
        iteratorTest.test1();
    }

    public void test1() {
        // 创建集合
        ArrayList<String> sites = new ArrayList<String>();
        sites.add("Google");
        sites.add("Runoob");
        sites.add("Taobao");
        sites.add("Zhihu");

        Iterator<String> it = sites.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

}
