package com.example.noembellish;

public class Test {
    public static void main(String[] args) {
        StaticDemo s1 = new StaticDemo("对象1");
        StaticDemo s2 = new StaticDemo("对象2");

        StaticDemo.showCount(); // ✅ 直接类名调用静态方法，输出：创建了2个对象
        s1.showName(); // 输出：名称：对象1，总数量：2
        s2.showName(); // 输出：名称：对象2，总数量：2
        System.out.println(StaticDemo.count);

        Parent p = new Parent();
        p.finalMethod(); // 输出：这是final方法
    }
}
