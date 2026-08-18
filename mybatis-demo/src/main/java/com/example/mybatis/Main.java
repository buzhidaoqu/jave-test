package com.example.mybatis;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.*;

import java.io.InputStream;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        // 1. 读配置，建 SqlSessionFactory
        InputStream is = Resources.getResourceAsStream("mybatis-config.xml");
        SqlSessionFactory factory = new SqlSessionFactoryBuilder().build(is);

        // 2. 开会话（autoCommit=true 方便演示增删改）
        try (SqlSession session = factory.openSession(true)) {
            UserMapper mapper = session.getMapper(UserMapper.class);

            // 查全部
            System.out.println("=== 全部用户 ===");
            List<User> users = mapper.findAll();
            users.forEach(System.out::println);

            // 按 id 查
            System.out.println("\n=== id=1 ===");
            System.out.println(mapper.findById(1));

            // 插入（自增主键回填）
            User u = new User();
            u.setName("王五");
            u.setAge(30);
            mapper.insert(u);
            System.out.println("\n=== 插入后，回填主键 id=" + u.getId() + " ===");

            // 更新
            u.setAge(31);
            mapper.update(u);
            System.out.println("=== 更新后 ===");
            System.out.println(mapper.findById(u.getId()));

            // 删除
            mapper.deleteById(u.getId());
            System.out.println("\n=== 删除后剩余 ===");
            mapper.findAll().forEach(System.out::println);
        }
    }
}
