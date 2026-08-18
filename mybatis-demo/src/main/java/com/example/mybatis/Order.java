package com.example.mybatis;

/**
 * 订单实体，一对一关联一个 User（下单方）。
 */
public class Order {
    private Integer id;
    private Double amount;
    private User user; // 关联的用户对象（一对一，association）
    private java.util.List<OrderItem> items; // 订单明细列表（一对多，collection）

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

    public java.util.List<OrderItem> getItems() {
        return items;
    }

    public void setItems(java.util.List<OrderItem> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        return "Order{id=" + id + ", amount=" + amount + ", user=" + user + ", items=" + items + '}';
    }
}
