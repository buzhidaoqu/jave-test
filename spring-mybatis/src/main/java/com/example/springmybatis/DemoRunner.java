package com.example.springmybatis;

import com.example.springmybatis.entity.User;
import com.example.springmybatis.mapper.UserMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class DemoRunner implements CommandLineRunner {

    // Spring 整合后：直接注入 Mapper，无需手动 SqlSessionFactory / getMapper
    private final UserMapper userMapper;

    public DemoRunner(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public void run(String... args) {
        System.out.println("=== 全部用户 ===");
        userMapper.findAll().forEach(System.out::println);

        System.out.println("\n=== 动态 SQL：按 name 模糊查 '张' ===");
        Map<String, Object> params = new HashMap<>();
        params.put("name", "张");
        List<User> list = userMapper.searchByIf(params);
        list.forEach(System.out::println);

        System.out.println("\n=== 插入一条新用户 ===");
        User u = new User();
        u.setName("赵六");
        u.setAge(28);
        u.setEmail("zhaoliu@example.com");
        u.setStatus("ACTIVE");
        userMapper.insert(u);
        System.out.println("插入后回填主键 id = " + u.getId());

        System.out.println("\n=== 插入后按 id 查 ===");
        System.out.println(userMapper.findById(u.getId()));
    }
}
