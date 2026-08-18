package com.example.mybatis;

import java.util.List;

public class User {
    private Integer id;
    private String name;
    private Integer age;
    private String email;
    private String status;
    private List<Order> orders; // 一对多：该用户下的订单列表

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

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', age=" + age
                + ", email='" + email + "', status='" + status
                + "', orders=" + orders + "}";
    }
}
