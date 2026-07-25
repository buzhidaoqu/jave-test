package com.example.high;

import java.util.HashSet;

public class HashSetTest {
    public static void main(String[] args) {
        HashSetTest hashSetTest = new HashSetTest();
        hashSetTest.test1();
    }

    public void test1() {
        HashSet<String> sites = new HashSet<String>();
        sites.add("Google");
        sites.add("Runoob");
        sites.add("Taobao");
        sites.add("Zhihu");
        sites.add("Runoob"); // 重复的元素不会被添加
        System.out.println(sites);
        sites.remove("Taobao"); // 删除元素，删除成功返回 true，否则为 false
        System.out.println(sites);
        sites.clear(); // 删除集合中所有元素可
        System.out.println(sites);

    }
}
