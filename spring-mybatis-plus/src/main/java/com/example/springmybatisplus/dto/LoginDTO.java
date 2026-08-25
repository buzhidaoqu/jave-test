package com.example.springmybatisplus.dto;

// 登录入参 DTO：前端传来的手机号 + 密码。
// 用 DTO 接，不直接用 Users 实体（实体是数据库映射，不该接收前端密码明文当字段用）。
public class LoginDTO {
    private String phone;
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
