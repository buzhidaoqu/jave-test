package com.example.springmybatisplus;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// 扫描 mapper 接口所在包（也可在每个 Mapper 上写 @Mapper，二选一即可）
@MapperScan("com.example.springmybatisplus.mapper")
public class SpringMybatisPlusApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringMybatisPlusApplication.class, args);
    }
}
