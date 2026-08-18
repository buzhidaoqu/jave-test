package com.example.mybatis;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.*;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

import com.example.mybatis.OrderMapper;
import com.example.mybatis.UserMapper;

public class Main {
    public static void main(String[] args) throws Exception {
        // 1. 读配置，建 SqlSessionFactory
        InputStream is = Resources.getResourceAsStream("mybatis-config.xml");
        SqlSessionFactory factory = new SqlSessionFactoryBuilder().build(is);

        // 2. 开会话（autoCommit=true 方便演示增删改）
        try (SqlSession session = factory.openSession(true)) {
            UserMapper mapper = session.getMapper(UserMapper.class);

            // // 查全部
            // System.out.println("=== 全部用户 ===");
            // List<User> users = mapper.findAll();
            // users.forEach(System.out::println);

            // ===== 关联映射演示（一对一：订单 -> 用户） =====
            System.out.println("\n=== findOrderWithUser（订单 id=1 及其用户） ===");
            OrderMapper orderMapper = session.getMapper(OrderMapper.class);
            System.out.println(orderMapper.findOrderWithUser(1));

            // // ===== 关联映射演示（一对多：用户 -> 订单列表） =====
            // System.out.println("\n=== findUserWithOrders（用户 id=2 及其所有订单） ===");
            // UserMapper userMapper = session.getMapper(UserMapper.class);
            // System.out.println(userMapper.findUserWithOrders(2));

            // ===== 综合关联：association(用户) + collection(明细) 共存 =====
            // System.out.println("\n=== findOrderDetail（订单 id=1：用户 + 明细列表） ===");
            // System.out.println(orderMapper.findOrderDetail(1));

            // ===== 动态 SQL 演示 =====

            // // 1. if：传哪些条件就拼哪些（这里只传 name，只按 name 模糊查）
            // System.out.println("\n=== searchByIf（按 name 模糊查） ===");
            // Map<String, Object> ifParams = new java.util.HashMap<>();
            // ifParams.put("name", "张");
            // mapper.searchByIf(ifParams).forEach(System.out::println);

            // // 2. choose：多选一，只拼第一个命中的（传了 name 就用 name，忽略 email）
            // System.out.println("\n=== searchByChoose（优先 name，否则 email，否则 ACTIVE） ===");
            // Map<String, Object> chooseParams = new java.util.HashMap<>();
            // chooseParams.put("name", "李");
            // chooseParams.put("email", "noone@example.com"); // 不会被用上，因为 name 先命中
            // mapper.searchByChoose(chooseParams).forEach(System.out::println);

            // 3. foreach：按 id 列表批量查 IN (...)
            // System.out.println("\n=== findByIds（批量查 id=1,2,3） ===");
            // mapper.findByIds(List.of(1, 2, 3)).forEach(System.out::println);

            // // 按 id 查
            // System.out.println("\n=== id=1 ===");
            // System.out.println(mapper.findById(1));

            // // 插入（自增主键回填）
            // User u = new User();
            // u.setName("王五");
            // u.setAge(30);
            // mapper.insert(u);
            // System.out.println("\n=== 插入后，回填主键 id=" + u.getId() + " ===");

            // // 更新
            // u.setAge(31);
            // mapper.update(u);
            // System.out.println("=== 更新后 ===");
            // System.out.println(mapper.findById(u.getId()));

            // // 删除
            // mapper.deleteById(u.getId());
            // System.out.println("\n=== 删除后剩余 ===");
            // mapper.findAll().forEach(System.out::println);
        }
    }
}
