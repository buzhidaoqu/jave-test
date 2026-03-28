package com.plj.Reg;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegDemo01 {
    public static void main(String[] args) {
        // 1. 极简：String 自带（日常快速校验）
        String str = "13800138000";
        boolean res = str.matches("1[3-9]\\d{9}");
        System.out.println(res);
        // 2. 标准用法：Pattern + Matcher（查找、分组、替换）
        String content = "我的电话：13812345678，备用：15987654321";
        String reg = "1[3-9]\\d{9}";
        Pattern pattern = Pattern.compile(reg);
        Matcher matcher = pattern.matcher(content);
        // 循环查找所有手机号
        while (matcher.find()) {
            System.out.println("找到号码：" + matcher.group());
        }
        // 替换脱敏
        String masked = content.replaceAll(reg, "****");
        System.out.println(masked);

        // 五、分组匹配（() 重点，提取局部内容）
        // 提取邮箱用户名和域名
        String email = "test@qq.com";
        String regEmail = "(\\w+)@(\\w+\\.\\w+)";
        Pattern patternEmail = Pattern.compile(regEmail);
        Matcher matcherEmail = patternEmail.matcher(email);
        if (matcherEmail.find()) {
            System.out.println("用户名：" + matcherEmail.group(1));
            System.out.println("域名：" + matcherEmail.group(2));
        }

    }
}
