package com.example.pubby;

import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class RunoobDateTest {
    public static void main(String[] args) {
        RunoobDateTest test = new RunoobDateTest();
        // test.test1();
        // test.test2();
        test.test3();
        // test.test4();
        // test.test5();
        // test.test6();
        // test.test7();
        // test.test8();
        // test.test9();
        // test.test10();
        // test.test11();
    }

    public void test1() {
        // 获取当前日期
        LocalDate today = LocalDate.now();
        System.out.println("当前日期: " + today);

        // 创建特定日期
        LocalDate nationalDay = LocalDate.of(2025, 10, 1);
        System.out.println("国庆节: " + nationalDay);

        // 日期加减
        LocalDate tomorrow = today.plusDays(1);
        LocalDate nextMonth = today.plusMonths(1);
        LocalDate lastYear = today.minusYears(1);

        System.out.println("明天: " + tomorrow);
        System.out.println("下个月: " + nextMonth);
        System.out.println("去年今天: " + lastYear);

        LocalDate parsedDate = LocalDate.parse("2023-05-15");
        System.out.println("解析后的日期: " + parsedDate);

    }

    public void test2() {
        // 获取当前时间
        LocalTime currentTime = LocalTime.now();
        System.out.println("当前时间: " + currentTime);
        LocalTime time = LocalTime.of(14, 30, 45); // 14:30:45
        int hour = time.getHour(); // 14
        int minute = time.getMinute(); // 30
        int second = time.getSecond(); // 45
        System.out.println("小时: " + hour + " 分钟: " + minute + " 秒: " + second);
    }

    // LocalDateTime (日期时间)
    public void test3() {

        LocalDateTime localDate = LocalDateTime.now();
        System.out.println("当前日期时间: " + localDate);
        LocalDateTime dateTime1 = LocalDateTime.of(2023, 5, 15, 14, 30);
        LocalDateTime dateTime2 = LocalDateTime.of(2023, 5, 16, 14, 30);

        boolean isBefore = dateTime1.isBefore(dateTime2); // true
        boolean isAfter = dateTime1.isAfter(dateTime2); // false
        boolean isEqual = dateTime1.isEqual(dateTime2); // false
        System.out.println("isBefore: " + isBefore);
        System.out.println("isAfter: " + isAfter);
        System.out.println("isEqual: " + isEqual);

        // 需要时区信息
        ZoneId zone = ZoneId.systemDefault();
        ZonedDateTime zdt = localDate.atZone(zone);
        Instant instant = zdt.toInstant();
        long epochMilli = instant.toEpochMilli(); // 获取毫秒时间戳
        System.out.println("时间戳: " + epochMilli);

    }

    // ZonedDateTime (带时区日期时间)
    public void test4() {
        ZonedDateTime zdt = ZonedDateTime.now();
        ZonedDateTime nyTime = zdt.withZoneSameInstant(ZoneId.of("America/New_York"));
        ZoneId zone = zdt.getZone(); // 获取时区
        System.out.println("当前时间: " + zdt);
        System.out.println("纽约时间: " + nyTime);
        System.out.println("时区: " + zone);
    }

    // Instant (时间戳)
    public void test5() {
        Instant now = Instant.now();
        Instant later = now.plusSeconds(60); // 60秒后
        System.out.println("60秒后的时间戳: " + later);
        long epochMilli = now.toEpochMilli(); // 获取毫秒时间戳
        System.out.println("当前时间戳: " + epochMilli);
    }

    // Date 方法
    public void test6() {
        // after(指定日期 DATE) 方法 在指定日期之后返回true before() 方法 在指定日期之前返回true
        Date date = new Date();
        Date later = new Date();
        later.setTime(date.getTime() - 60000); // 60秒前
        System.out.println("date是否在later之后: " + date.after(later));

        // clone() 方法
        Date cloneDate = (Date) date.clone();
        System.out.println("cloneDate: " + cloneDate);

        // setTime(毫秒时间戳) 方法 设置日期时间

        date.setTime(1694502400000L); // 2023-10-10 00:00:00
        System.out.println("date: " + date);

        // toString() 方法 返回日期时间字符串
        System.out.println("date: " + date.toString());
    }

    // SimpleDateFormat 格式化日期
    public void test7() {
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String formattedDate = sdf.format(date);
        System.out.println("格式化后的日期: " + formattedDate);
    }

    // 转换符
    public void test8() {
        // 使用printf格式化日期
        Date date = new Date();
        System.out.printf("当前日期: %tF %tT%n", date, date);

        System.out.printf("当前日期: %1$s %1$tF %1$tT%n", date);

        String formattedDate = String.format(Locale.US, "%1$tF %1$tT%n", date);
        System.out.println("格式化后的日期: " + formattedDate);
    }

    // Java 休眠(sleep)
    public void test9() {
        try {
            System.out.println(new Date() + "\n");
            Thread.sleep(1000 * 3); // 休眠3秒
            System.out.println(new Date() + "\n");
        } catch (Exception e) {
            System.out.println("Got an exception!");
        }
    }

    // Calendar 类 日期时间类的抽象类，提供了日期时间的表示和操作方法
    public void test10() {
        Calendar c1 = Calendar.getInstance();
        c1.set(2009, 6, 12);
        int hour = c1.get(Calendar.HOUR_OF_DAY);
        int minute = c1.get(Calendar.MINUTE);
        int second = c1.get(Calendar.SECOND);
        System.out.println("当前日期: " + c1.get(Calendar.YEAR));
        System.out.println("当前时间: " + hour + ":" + minute + ":" + second);
    }

    // DateTimeFormatter 格式化日期时间
    public void test11() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDate = now.format(formatter);
        System.out.println("格式化后的日期时间: " + formattedDate);
    }
}
