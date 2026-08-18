package com.example.mybatis;

/**
 * 订单实体，一对一关联一个 User（下单方）。
 */
public class Order {
    private Integer id;
    private Double amount;
    private User user; // 关联的用户对象

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Order{id=" + id + ", amount=" + amount + ", user=" + user + '}';
    }
}
