package com.example.springmybatisplus.service;

import org.springframework.stereotype.Service;

/**
 * 实现方式二：从远程 API 查（"工人 B"）。
 * 同样 implements UserService，遵守同一份合同。
 * 用 @Service 注册成 Bean，默认 key = "apiUserServiceImpl"。
 */
@Service
public class ApiUserServiceImpl implements UserService {

    @Override
    public String getById(Long id) {
        // 真实项目里这里调 HTTP 接口；示例直接返回说明文字
        return "【远程API实现】查到的用户 id=" + id;
    }
}
