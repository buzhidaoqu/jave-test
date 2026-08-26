package com.example.springmybatisplus.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import jakarta.annotation.Resource;

/**
 * 注册 JWT 拦截器：拦截 /api/**，但放行登录接口 /api/login（否则登录死循环）。
 * 对应文档 15. 登录态 JWT.md 第六节 坑1。
 * 跨域由 CorsConfig 单独负责，这里只管拦截器 + 静态资源映射。
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Resource
    private JwtInterceptor jwtInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/api/**")                 // 拦截所有 api 请求
                .excludePathPatterns("/api/login")           // ✅ 放行登录接口
                .excludePathPatterns("/api/file/**")         // ✅ 放行文件上传（演示用，免 Token）
                .excludePathPatterns("/v3/api-docs/**")      // ✅ 放行 Swagger/OpenAPI 文档 JSON
                .excludePathPatterns("/doc.html")            // ✅ 放行 Knife4j 文档页面
                .excludePathPatterns("/webjars/**")          // ✅ 放行 Knife4j 静态资源
                .excludePathPatterns("/favicon.ico");        // ✅ 避免控制台 401 噪声
    }

    /**
     * 静态资源映射：把上传后的文件通过 HTTP 暴露出去。
     * 不配这个，文件虽然存到磁盘了，但前端用 URL 访问会 404。
     * 对应文档 16. 文件上传.md 坑3。
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/files/**")           // 对外 URL 前缀：http://域名/files/xxx.jpg
                .addResourceLocations("file:/tmp/uploads/"); // 实际磁盘目录（file: 前缀表示本地文件系统）
    }
}
