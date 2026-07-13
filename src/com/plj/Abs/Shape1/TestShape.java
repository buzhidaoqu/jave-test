package com.plj.Abs.Shape1;

public class TestShape {
    public static void main(String[] args) {
        // 错误：抽象类不能直接实例化
        // Shape shape = new Shape();

        // 正确：实例化子类
        Shape circle = new Circle();
        circle.setColor("红色");
        circle.draw(); // 输出：画一个红色的圆形
    }
    
}
