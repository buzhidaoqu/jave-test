package com.example.springmybatisplus.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

/**
 * 全局 CORS 配置：允许前端跨域调用（本地联调用）。
 * 用 CorsFilter（Servlet 过滤器）而非 WebMvcConfigurer.addCorsMappings，
 * 原因是：过滤器优先级高于 Spring 的拦截器（如 JwtInterceptor），
 * 能保证 OPTIONS 预检请求也带上 CORS 头，避免"拦截器放行了 OPTIONS 但没加 CORS 头"导致的跨域失败。
 * 对应文档 14. 跨域 CORS.md。
 * 生产环境建议用 Nginx 反向代理捂成同域，而非放开 CORS。
 */
@Configuration
public class CorsConfig {

    // @Bean
    // public CorsFilter corsFilter() {
    // CorsConfiguration config = new CorsConfiguration();
    // // allowCredentials(true) 时 Allowed-Origin 不能是 "*"，必须写具体 origin
    // config.setAllowedOriginPatterns(List.of(
    // "http://localhost:5173",
    // "http://localhost:5174",
    // "http://localhost:5175"));
    // config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
    // config.setAllowedHeaders(List.of("*"));
    // config.setAllowCredentials(true);

    // UrlBasedCorsConfigurationSource source = new
    // UrlBasedCorsConfigurationSource();
    // source.registerCorsConfiguration("/**", config); // 对所有路径生效
    // return new CorsFilter(source);
    // }

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOriginPatterns("*")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*")
                        .allowCredentials(true);
            }
        };
    }

}
