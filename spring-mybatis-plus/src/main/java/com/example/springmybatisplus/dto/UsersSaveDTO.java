package com.example.springmybatisplus.dto;

/**
 * 入参 DTO（Data Transfer Object）：前端 POST 新增用户时传递的数据。
 * 只含前端允许传的字段，绝不包含 id / status 等由后端控制的字段。
 */
public class UsersSaveDTO {
    private String name;
    private Integer age;
    private String email;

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

}
