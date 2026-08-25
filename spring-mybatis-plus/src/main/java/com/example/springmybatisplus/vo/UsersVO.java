package com.example.springmybatisplus.vo;

// 用户出参 VO
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

public class UsersVO {
    // id 用 String：若以后用雪花算法 Long 型 ID（如 192834756182943），
    // 直接给前端 Number 会丢精度（JS 最大安全整数 2^53），用 String 最稳妥
    private String id;
    private String name;
    private Integer age;
    private String email;

    // 时间字段：返回给前端时格式化成可读字符串（与 entity 保持一致）
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;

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

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}
