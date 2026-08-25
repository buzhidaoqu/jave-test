package com.example.springmybatisplus.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.example.springmybatisplus.common.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

import io.jsonwebtoken.Claims;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * JWT 拦截器：校验除登录/预检外所有 /api/** 请求的 Token。
 * 对应文档 15. 登录态 JWT.md 第六节。
 */
@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Resource
    private JwtUtil jwtUtil;

    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse resp, Object handler) throws Exception {
        // 1. 放行 OPTIONS 预检（配合 CORS，否则跨域死循环）
        if ("OPTIONS".equalsIgnoreCase(req.getMethod())) {
            return true;
        }
        // 2. 从 Header 取 Token：Authorization: Bearer xxx
        String auth = req.getHeader("Authorization");
        if (auth == null || !auth.startsWith("Bearer ")) {
            writeUnauthorized(resp, "未登录或Token缺失");
            return false;
        }
        String token = auth.substring(7);
        try {
            Claims claims = jwtUtil.parse(token);
            // 把 userId 放进 request 属性，后续 Controller 可取
            req.setAttribute("userId", claims.getSubject());
            return true;
        } catch (Exception e) {
            writeUnauthorized(resp, "Token 已过期或无效");
            return false;
        }
    }

    /** 返回统一结构的 401 JSON，避免前端只收到裸 401 无 message */
    private void writeUnauthorized(HttpServletResponse resp, String message) throws Exception {
        resp.setStatus(HttpStatus.UNAUTHORIZED.value());
        resp.setContentType(MediaType.APPLICATION_JSON_VALUE);
        resp.setCharacterEncoding("UTF-8");
        Map<String, Object> body = new java.util.HashMap<>();
        body.put("code", 40100);
        body.put("message", message);
        resp.getWriter().write(new ObjectMapper().writeValueAsString(body));
    }
}
