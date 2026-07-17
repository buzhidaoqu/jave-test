package com.example.pubby;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexExample1 {
    public static void main(String[] args) {
        RegexExample1 test = new RegexExample1();
        test.test2();
    }

    public void test1() {
        String content = "I am noob " +
                "from runoob.com.";

        String pattern = ".*runoob.*";

        boolean isMatch = Pattern.matches(pattern, content);
        System.out.println("是否匹配: " + isMatch);
    }

    public void test2() {
        // 1. 简单匹配（String.matches()）
        boolean isEmail = "test@example.com".matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
        System.out.println("是否为邮箱: " + isEmail);

        // 2. Pattern 和 Matcher（更灵活）
        Pattern pattern = Pattern.compile("1[3-9]\\d{9}");
        String text = "联系我们: 张三(13812345678), 李四(13987654321)";
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {// [ [13812345678] , [13987654321] ]
            System.out.println(matcher.group());
        }

        // 3. 分组捕获
        Pattern groupPattern = Pattern.compile("([\\u4e00-\\u9fa5]+)\\s+(\\d+)");
        Matcher groupMatcher = groupPattern.matcher("张三 25 , 李四 30");
        while (groupMatcher.find()) {// [[张三，25],[李四，30]]
            String name = groupMatcher.group(1); // 张三
            String age = groupMatcher.group(2); // 25
            System.out.println("姓名: " + name + ", 年龄: " + age);
        }

        // 4. 替换操作
        String clean = "敏感词".replaceAll("敏感词", "*");
        String date = "2026-07-16".replaceAll("(\\d{4})-(\\d{2})-(\\d{2})", "$2/$3/$1");
    }
}
