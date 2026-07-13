package com.plj.String;

public class StringDemo01 {
    public static void main(String[] args) {
        // String 是不可变字符串，所有方法都不会修改原字符串，而是返回新字符串。
        // 1. 获取字符串信息
        String str = "Hello Java";
        // 1. 获取字符串长度
        System.out.println(str.length()); // 10
        // 2. 获取字符串指定索引的字符
        System.out.println(str.charAt(0)); // H
        // 3. 获取字符/子串第一次出现的索引
        System.out.println(str.indexOf('l')); // 2
        System.out.println(str.indexOf("Java")); // 6
        // 4. 获取子串第一次出现的索引（从后往前）
        System.out.println(str.lastIndexOf("a")); // 9
    }
}
