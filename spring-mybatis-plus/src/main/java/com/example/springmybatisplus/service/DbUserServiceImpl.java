package com.example.springmybatisplus.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * 实现方式一：从数据库查（"工人 A"）。
 * 用 @Service 让 Spring 扫描并注册成 Bean，默认 key = "dbUserServiceImpl"。
 * @Primary：同类型多个时，@Autowired 按类型找会优先选我（默认实现）。
 */
@Service
@Primary
public class DbUserServiceImpl implements UserService {

    @Override
    public String getById(Long id) {
        // 真实项目里这里查数据库；示例直接返回说明文字
        return "【数据库实现】查到的用户 id=" + id;
    }
}
