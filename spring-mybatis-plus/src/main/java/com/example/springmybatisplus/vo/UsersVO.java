package com.example.springmybatisplus.vo;

// 用户出参 VO
public class UsersVO {
    // id 用 String：若以后用雪花算法 Long 型 ID（如 192834756182943），
    // 直接给前端 Number 会丢精度（JS 最大安全整数 2^53），用 String 最稳妥
    private String id;
    private String name;
    private Integer age;
    private String email;

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getAge() {
        return age;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
