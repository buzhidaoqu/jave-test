package com.example.springmybatisplus.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springmybatisplus.common.JwtUtil;
import com.example.springmybatisplus.common.ResultCode;
import com.example.springmybatisplus.common.Results;
import com.example.springmybatisplus.dto.LoginDTO;
import com.example.springmybatisplus.entity.Users;
import com.example.springmybatisplus.service.UsersBizService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;

/**
 * 登录接口：POST /api/login 校验手机号 + 密码，成功返回 Token。
 * 对应文档 15. 登录态 JWT.md 第五节。
 */
@Tag(name = "登录认证", description = "手机号+密码登录，返回 JWT")
@RestController
@RequestMapping("/api")
public class LoginController {

    @Resource
    private UsersBizService usersBizService;

    @Resource
    private JwtUtil jwtUtil;

    @Operation(summary = "用户登录", description = "手机号 + 密码登录，成功返回 JWT token")
    @PostMapping("/login")
    public Results<Map<String, Object>> login(@RequestBody LoginDTO dto) {
        // 1. 查库校验手机号 + 密码（学习阶段明文比对；生产必须 BCrypt matches）
        Users user = usersBizService.checkLogin(dto.getPhone(), dto.getPassword());
        if (user == null) {
            return Results.fail(ResultCode.PARAM_ERROR, "手机号或密码错误");
        }
        // 2. 签发 Token（payload 放 userId 与手机号）
        String token = jwtUtil.generate(user.getId().longValue(), user.getPhone());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("phone", user.getPhone());
        data.put("username", user.getName() + "222");
        return Results.success(data);
    }
}
