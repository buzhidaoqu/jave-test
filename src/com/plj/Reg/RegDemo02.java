package com.plj.Reg;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegDemo02 {
    public static void main(String[] args) {
        // 手机号脱敏
        String text = "13812345678";
        Pattern p = Pattern.compile("(\\d{3})\\d{4}(\\d{4})");
        Matcher m = p.matcher(text);
        // $1 代表第一分组，$2第二分组
        String res = m.replaceAll("$1****$2");
        System.out.println(res); // 138****5678

        Matcher m2 = p.matcher(text);
        if (m2.find()) {
            System.out.println(m2.group(1)); // 138
            System.out.println(m2.group(2)); // 5678
        }
    }
}
