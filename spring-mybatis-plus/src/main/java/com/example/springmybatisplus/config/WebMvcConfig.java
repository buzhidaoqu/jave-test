package com.example.springmybatisplus.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import jakarta.annotation.Resource;

/**
 * 注册 JWT 拦截器：拦截 /api/**，但放行登录接口 /api/login（否则登录死循环）。
 * 对应文档 15. 登录态 JWT.md 第六节 坑1。
 * 跨域由 CorsConfig 单独负责，这里只管拦截器。
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Resource
    private JwtInterceptor jwtInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/api/**")           // 拦截所有 api 请求
                .excludePathPatterns("/api/login");   // ✅ 放行登录接口
    }
}
