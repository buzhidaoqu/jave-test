package com.example.mybatis;

/**
 * 订单明细：一笔订单里的一件商品（数量 + 商品名）。
 */
public class OrderItem {
    private Integer id;
    private String productName;
    private Integer quantity;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "OrderItem{id=" + id + ", productName='" + productName
                + "', quantity=" + quantity + '}';
    }
}
