package com.example.springmybatisplus.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("user")   // 对应表名（表名=类名时可省略，这里写上更清晰）
public class User {
    @TableId(type = IdType.AUTO)   // 主键，自增（插入后 id 自动回填）
    private Integer id;
    private String name;
    private Integer age;
    private String email;
    private String status;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', age=" + age
                + ", email='" + email + "', status='" + status + "'}";
    }
}
