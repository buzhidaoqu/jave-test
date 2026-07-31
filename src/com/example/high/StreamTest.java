package com.example.high;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamTest {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("a", "bb", "ccc", "a");

        // 过滤、去重、转换、排序、收集
        List<Integer> res = list.stream()
                .filter(s -> s.length() > 1)
                .distinct()
                .map(String::length)
                .sorted()
                .collect(Collectors.toList());
        System.out.println(String.valueOf(res));

        // 匹配
        boolean has = list.stream().anyMatch(s -> s.equals("bb"));

        // 求和
        int sum = list.stream().mapToInt(String::length).sum();
    }
}
