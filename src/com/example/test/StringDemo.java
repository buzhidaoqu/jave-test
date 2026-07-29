package com.example.test;

public class StringDemo {
    public static void main(String[] args) {

    }

    // 字符串比较
    public static void compareStrings() {
        String str = "Hello World";
        String anotherString = "hello world";
        Object objStr = str;

        System.out.println(str.compareTo(anotherString));
        System.out.println(str.compareToIgnoreCase(anotherString)); // 忽略大小写
        System.out.println(str.compareTo(objStr.toString()));
    }

    // 字符串反转
    public static void reverseString() {
        String str = "Hello World";
        StringBuilder reversed = new StringBuilder(str);
        reversed.reverse();
        System.out.println(reversed.toString());
    }

    // split(string) 方法通过指定分隔符将字符串分割为数组：
    public static void splitString() {
        String str = "Hello,World,Java";
        String[] parts = str.split(",");
        for (String part : parts) {
            System.out.println(part);
        }
    }

    // 字符串搜索 indexOf()
    public static void searchString() {
        String str = "Hello World";
        int index = str.indexOf("World");
        System.out.println(index);
    }
}
