package com.plj.Abs.Shape1;

// 1. 定义抽象类（用abstract修饰）
public abstract class Shape {
    protected String color;

    public void setColor(String color) {
        this.color = color;
        System.out.println("颜色为：" + color);
    }

    // 抽象方法（只有声明，没有方法体，用abstract修饰）
    // 这个方法是“模板要求”，子类必须实现

    public abstract void draw();
}
