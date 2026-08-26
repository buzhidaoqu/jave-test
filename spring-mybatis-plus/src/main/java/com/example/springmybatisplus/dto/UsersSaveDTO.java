package com.example.springmybatisplus.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 入参 DTO（Data Transfer Object）：前端 POST 新增用户时传递的数据。
 * 只含前端允许传的字段，绝不包含 id / status 等由后端控制的字段。
 * 校验注解声明在字段上，Controller 入参加 @Valid 即自动生效（见 UsersApiController）。
 */
public class UsersSaveDTO {
    @NotBlank(message = "用户名不能为空")
    @Schema(description = "用户名", example = "张三")
    private String name;

    @NotNull(message = "年龄必填")
    private Integer age;

    @Email(message = "邮箱格式不正确")
    private String email;

    // 登录手机号（手机号登录用）
    private String phone;

    // 登录密码（留空则使用默认密码 123456，仅演示用）
    private String password;

    // 写一个name,age,email的getter和setter方法
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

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
