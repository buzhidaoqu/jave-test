package com.example.pubby;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Date;

public class NumberStringText {
    public static void main(String[] args) {
        NumberStringText numberText = new NumberStringText();
        // numberText.test1();
        // numberText.test2();
        // numberText.test3();
        // numberText.test4();
        // numberText.test5();
        // numberText.test6();
        numberText.test8();
        // numberText.test9();
    }

    public void test1() {
        // 装箱
        Integer a = 10; // 编译器转换为 Integer.valueOf(10)

        // 解箱箱
        int b = a.intValue(); // 编译器转换为 a.intValue()
        System.out.println(b);
    }

    // 数值比较,转换为同一类型后比较
    public void test2() {
        Integer a = 20;
        Double b = 20.00;
        System.out.println(a.doubleValue() == b.doubleValue());// true
    }

    // 大数运算
    public void test3() {
        BigInteger a = new BigInteger("100");
        BigDecimal b = new BigDecimal("200.00");
        System.out.println(a.add(new BigInteger("300")));// 300

        BigDecimal product = b.multiply(new BigDecimal("2"));
        System.out.println(product);//
    }

    // 数字格式化
    public void test4() {
        NumberFormat numberFormat = NumberFormat.getCurrencyInstance();
        System.out.println(numberFormat.format(100.00));// $100.00

        DecimalFormat decimalFormat = new DecimalFormat("#,###.00");
        System.out.println(decimalFormat.format(1000000));// 1,000,000.00
    }

    // 随机数生成
    public void test5() {
        // 生成[0.0, 1.0)之间的随机数
        double random = Math.random();
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        System.out.println(decimalFormat.format(random));

        // 生成[1, 100)之间的随机数

        int randomInt = (int) (random * 100 + 1);
        System.out.println(randomInt);
    }

    // 常用方法
    public void test6() {
        // toString() 方法用于返回以一个字符串表示的 Number 对象值。
        Integer a = 10;
        System.out.println(a.toString());// 10

        // 将 Number 对象转换为xxx数据类型的值并返回。
        int b = a.intValue();
        System.out.println(b);// 10

        // intValue() 方法用于返回 Number 对象的 int 值。
        // ValueOf() 返回一个 Number 对象指定的内置数据类型 Integer.valueOf(10)
        // parseInt() 将字符串转换为 int 值 Integer.parseInt("10")
        // toString() 方法用于返回以一个字符串表示的 Number 对象值。 Integer.toString(10)

        // ceil() 方法用于返回大于等于指定 double 值的最小 double 值。
        // abs() 方法用于返回指定 double 值的绝对值。
        // floor() 方法用于返回小于等于指定 double 值的最大 double 值。
        // round() 方法用于返回四舍五入后的 double 值。
        // min() 方法用于返回两个 double 值中的较小值。
        // max() 方法用于返回两个 double 值中的较大值。

    }

    // String.format() 方法
    public void test7() {
        System.out.println(String.format("圆周率: %.4f", Math.PI));
        System.out.println(String.format("|%4d|", 123));// | 123|
        // 千分位格式化
        System.out.println(String.format("金额: ¥%,d", 1234567));// 1,000,000

        Date now = new Date();
        System.out.println(String.format("当前时间: %tF", now));// 2023-08-24
    }

    // String 方法
    public void test8() {
        // 1. charAt() 方法用于返回指定索引处的字符
        // String s = "www.runoob.com";
        // char result = s.charAt(0);
        // System.out.println(result);// w

        // 2. compareTo() 方法用于两种方式的比较 返回值是整型，它是先比较对应字符的大小(ASCII码顺序)
        // String str1 = "Strings";
        // String str2 = "Strings";
        // String str3 = "Strings123";
        // int result = str1.compareTo(str2);
        // System.out.println(result);// 0
        // result = str2.compareTo(str3);
        // System.out.println(result);// 3
        // result = str3.compareTo(str1);
        // System.out.println(result); // -3

        // 3. concat() 方法用于将两个字符串连接起来
        // 4. contentEquals() 方法用于将此字符串与指定的 StringBuffer 比较。 返回值相同的字符序列，则返回 true；否则返回
        // false

        // 5. copyValueOf()
        // char[] Str1 = { 'h', 'e', 'l', 'l', 'o', ' ', 'r', 'u', 'n', 'o', 'o', 'b' };
        // String Str2 = "";
        // Str2 = String.copyValueOf(Str1);
        // System.out.println("返回结果：" + Str2);
        // Str2 = String.copyValueOf(Str1, 2, 6);
        // System.out.println("返回结果：" + Str2);

        // 6. String 中 == 比较引用地址是否相同，equals() 比较字符串的内容是否相同：

        // 7. getChars() 方法将字符从字符串复制到目标字符数组。
        // String Str1 = new String("www.runoob.com");
        // char[] Str2 = new char[6];
        // Str1.getChars(4, 10, Str2, 0);
        // System.out.println("返回结果：" + String.valueOf(Str2));

        // 8. indexOf() 方法用于返回指定子字符串的第一个字符的索引

        // 9. replace replaceAll
        // String Str = new String("www.google.com");
        // System.out.print("匹配成功返回值 :");
        // System.out.println(Str.replaceAll("(.*)google(.*)", "aaa.google.bbb"));

        // 10. subSequence() 方法返回一个新的字符序列，它是此序列的一个子序列

        // 11. substring() 方法返回一个新的字符串，它是此字符串的一个子字符串

        // 12. valueOf()

        // 13. split() 方法用于将此字符串拆分为子字符串数组
        // String str = "www.runoob.com";
        // String[] strArray = str.split("\\.");
        // System.out.println(Arrays.toString(strArray));// [www, runoob, com]

        // toCharArray() 方法用于将字符串转换为字符数组
        String Str = new String("www.runoob.com");

        System.out.println("返回值 :" + String.valueOf(Str.toCharArray()));
    }

    // StringBuilder StringBuffer 练习
    public void test9() {
        StringBuilder sb = new StringBuilder(10);
        sb.append("Runoob..");
        System.out.println(sb);
        sb.append("!");
        System.out.println(sb);
        sb.insert(8, "Java");
        System.out.println(sb + " " + sb.length());
        sb.delete(5, 8);
        System.out.println(sb);
    }
}
