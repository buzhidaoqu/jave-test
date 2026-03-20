package com.plj.Abs.Shape1;

public class Circle extends Shape {
    // 必须重写抽象父类的draw方法
    @Override
    public void draw() {
        System.out.println("画一个" + color + "的圆形");
    }
}
