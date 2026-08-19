package com.example.springmybatisplus.entity;

// 多表查询结果载体：MP 的 User 实体只映射单表，多表 JOIN 的结果用专门的 VO（View Object）接收
public class UserOrderVO {
    private Integer userId;
    private String userName;
    private Integer orderCount;     // 订单数
    private java.math.BigDecimal totalAmount;  // 订单总金额

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Integer getOrderCount() {
        return orderCount;
    }

    public void setOrderCount(Integer orderCount) {
        this.orderCount = orderCount;
    }

    public java.math.BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(java.math.BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "UserOrderVO{userId=" + userId + ", userName='" + userName + "'"
                + ", orderCount=" + orderCount + ", totalAmount=" + totalAmount + "}";
    }
}
