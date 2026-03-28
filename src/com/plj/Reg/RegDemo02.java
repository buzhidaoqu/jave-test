package com.plj.Reg;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegDemo02 {
    public static void main(String[] args) {
        // 手机号脱敏
        String text = "13812345678";
        Pattern p = Pattern.compile("(\\d{3})\\d{4}(\\d{4})");
        Matcher m = p.matcher(text);
        String res = m.replaceAll("$1****$2");
        System.out.println(res); // 138****5678
        // $1 代表第一分组，$2第二分组
    }
}
