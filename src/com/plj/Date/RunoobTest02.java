package com.plj.Date;

import java.util.Date;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RunoobTest02 {
    public static void main(String[] args) {
        // LocalDateTime 用于表示带时间的日期（年-月-日 时:分:秒）
        LocalDateTime now = LocalDateTime.now();
        // 日期格式化（转字符串）
        String formatted = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("当前时间: " + formatted);

        // Instant (时间戳)
        Instant instant = Instant.now();
        System.out.println("当前时间戳: " + instant);

    }
}
