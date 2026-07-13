package com.plj.Stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Test1 {
    public static void main(String[] args) {
        // 从集合创建
        List<String> list = Arrays.asList("a", "b", "c");
        Stream<String> stream1 = list.stream();
        stream1.forEach((s) -> System.out.println(s));

        // 从数组创建
        String[] array = { "x", "y", "z" };
        Stream<String> stream2 = Arrays.stream(array);
        stream2.forEach((s) -> System.out.println(s));

    }
}
