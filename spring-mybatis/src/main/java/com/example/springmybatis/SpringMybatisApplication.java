package com.example.springmybatis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;

@SpringBootApplication
// 扫描 mapper 接口所在包（也可在每个 Mapper 上写 @Mapper，二选一即可）
@MapperScan("com.example.springmybatis.mapper")
public class SpringMybatisApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringMybatisApplication.class, args);
    }
}
