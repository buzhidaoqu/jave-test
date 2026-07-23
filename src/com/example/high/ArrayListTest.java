package com.example.high;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ArrayListTest {
    public static void main(String[] args) {
        ArrayListTest arrayListTest = new ArrayListTest();
        // arrayListTest.test1();
        arrayListTest.test2();
    }

    public void test1() {
        ArrayList<String> sites = new ArrayList<String>();
        sites.add("Google");// 添加元素
        sites.add("Runoob");
        sites.add("Taobao");
        sites.add("Weibo");
        System.out.println(sites);
        System.out.println(sites.size()); // 大小
        System.out.println(sites.get(1)); // 获取元素
        sites.set(2, "Wiki"); // 设置元素
        System.out.println(sites);
        sites.remove(3); // 删除元素
        System.out.println(sites);

        for (String string : sites) {
            System.out.println(string);
        }
    }

    // 排序
    public void test2() {
        // ArrayList<String> sites = new ArrayList<String>();
        // sites.add("Taobao");
        // sites.add("Wiki");
        // sites.add("Runoob");
        // sites.add("Weibo");
        // sites.add("Google");
        // System.out.println(sites); // [Taobao, Wiki, Runoob, Weibo, Google]
        // Collections.sort(sites); // 字母排序
        // System.out.println(sites); // [Google, Runoob, Taobao, Weibo, Wiki]

        ArrayList<Integer> myNumbers = new ArrayList<Integer>();
        myNumbers.add(33);
        myNumbers.add(15);
        myNumbers.add(20);
        myNumbers.add(34);
        myNumbers.add(8);
        myNumbers.add(12);
        System.out.println(myNumbers);
        // Collections.sort(myNumbers);// 数字排序

        myNumbers.sort(Comparator.naturalOrder());// 数字排序，正序
        System.out.println(myNumbers); // [8, 12, 15, 20, 33, 34]
        myNumbers.sort(Comparator.reverseOrder());// 数字排序，倒序
        System.out.println(myNumbers); // [34, 33, 20, 15, 12, 8]
    }

}
