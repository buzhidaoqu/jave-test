package com.plj.Date;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class RunoobTest01 {
    public static void main(String[] args) {
        // LocalDate 用于表示不带时间的日期（年-月-日）
        // 获取当前日期
        LocalDate today = LocalDate.now();
        System.out.println("当前日期: " + today);
        // 创建特定日期
        LocalDate nationalDay = LocalDate.of(2026, 10, 1);
        System.out.println("国庆节: " + nationalDay);
        // 3. 字符串转日期（必须格式匹配）
        LocalDate parse = LocalDate.parse("2025-03-26");
        System.out.println("2025年3月26日: " + parse);

        // 二、获取日期信息
        System.out.println("当前日期的年份: " + today.getYear());
        System.out.println("当前日期的月份: " + today.getMonthValue());
        System.out.println("当前日期的日期: " + today.getDayOfMonth());

        // 三、日期加减（最常用！）
        LocalDate tomorrow = today.plusDays(1);
        System.out.println("明天: " + tomorrow);
        LocalDate yesterday = today.minusDays(1);
        System.out.println("昨天: " + yesterday);

        // 四、日期比较（判断先后）
        System.out.println("当前日期是否在国庆节之前: " + today.isBefore(nationalDay));
        System.out.println("当前日期是否在国庆节之后: " + today.isAfter(nationalDay));
        System.out.println("当前日期是否在国庆节相同: " + today.equals(nationalDay));

        // 五、日期修改（直接改年月日）
        LocalDate newDate = today.withYear(2026);
        System.out.println("2026年的当前日期: " + newDate);
        newDate = today.withMonth(10);
        System.out.println("10月的当前日期: " + newDate);
        newDate = today.withDayOfMonth(1);
        System.out.println("1号的当前日期: " + newDate);

        // 六、计算两个日期相差多少
        long days = ChronoUnit.DAYS.between(nationalDay, today); // 相差天数
        System.out.println("距离国庆节还有" + Math.abs(days) + "天");

        // 七、日期格式化（转字符串）
        String formatted = today.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        System.out.println("格式化后的日期: " + formatted);

    }
}
