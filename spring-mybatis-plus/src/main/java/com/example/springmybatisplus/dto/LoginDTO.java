package com.example.springmybatisplus.dto;

import io.swagger.v3.oas.annotations.media.Schema;

// 登录入参 DTO：前端传来的手机号 + 密码。
// 用 DTO 接，不直接用 Users 实体（实体是数据库映射，不该接收前端密码明文当字段用）。
@Schema(description = "登录请求参数")
public class LoginDTO {

    @Schema(description = "手机号", example = "13800000001")
    private String phone;

    @Schema(description = "密码", example = "123456")
    private String password;

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
