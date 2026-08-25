package com.example.springmybatisplus.common;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

/**
 * JWT 工具：签发 + 解析。
 * 对应文档 15. 登录态 JWT.md 第四节。
 * 密钥和过期时间从 application.yml 的 jwt.* 读，不硬编码。
 */
@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expire}")
    private long expire; // 毫秒

    private SecretKey getKey() {
        // HS256 需要至少 256bit 的密钥；用 Decoders.BASE64 或 hmacShaKeyFor 都行
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    /** 签发 Token：payload 只放非敏感信息（userId、username），绝不放大密码 */
    public String generate(Long userId, String phone) {
        return Jwts.builder()
                .subject(String.valueOf(userId))
                .claim("phone", phone)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expire))
                .signWith(getKey())
                .compact();
    }

    /** 解析 Token：过期或签名被篡改会抛异常，由拦截器捕获 */
    public Claims parse(String token) {
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
