package com.example.springmybatisplus.config;

import java.time.LocalDateTime;

import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;

/**
 * 自动填充处理器：实体字段标注了 @TableField(fill = ...) 时，由这里统一赋值。
 * - INSERT：create_time / update_time 都填当前时间
 * - UPDATE：只更新 update_time
 * 对应文档：MyBatis-Plus 自动填充（时间戳）。
 */
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    // SLF4J 日志对象（Spring Boot 自动接 Logback，输出到控制台 + ./logs/app.log）
    private static final Logger log = LoggerFactory.getLogger(MyMetaObjectHandler.class);

    @Override
    public void insertFill(MetaObject metaObject) {
        LocalDateTime now = LocalDateTime.now();
        // 严格模式：字段有值才不覆盖；这里用 strict 默认，字段无值时填充
        this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, now);
        this.strictInsertFill(metaObject, "updateTime", LocalDateTime.class, now);
        log.info("自动填充 INSERT：createTime/updateTime = {}", now);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        LocalDateTime now = LocalDateTime.now();
        this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, now);
        log.info("自动填充 UPDATE：updateTime = {}", now);
    }
}
