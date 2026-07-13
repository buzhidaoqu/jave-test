package com.plj.Stream;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test3 {
    public static void main(String[] args) {
        List<User> userList = Arrays.asList(
                new User(1L, "张三", 18),
                new User(2L, "李四", 25),
                new User(3L, "王五", 30));
        // filter(userList);
        // 1. filter 过滤筛选年龄大于20的用户
        List<User> filtered = userList.stream()
                .filter(user -> user.getAge() > 20)
                .collect(Collectors.toList());
        System.out.println(filtered);
        // 2. map 只提取所有用户名
        List<String> names = userList.stream()
                .map(u -> u.getName())
                .collect(Collectors.toList());
        System.out.println(names);
        // 3. flatMap 扁平化
        List<List<Integer>> list = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4));
        List<Integer> all = list.stream()
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
        System.out.println(all); // [1, 2, 3, 4]
        // 4. distinct 去重
        List<String> distinctList = Arrays.asList("a", "a", "b");
        List<String> unique = distinctList.stream().distinct().collect(Collectors.toList());
        System.out.println(unique); // [a, b]
        // 5. sorted 排序
        userList.stream()
                .sorted(Comparator.comparing(User::getAge))
                .collect(Collectors.toList());
        System.out.println(userList);

    }

}
