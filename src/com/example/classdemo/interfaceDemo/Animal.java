package com.example.classdemo.interfaceDemo;

interface Animal {
    public static final String name = "Animal";

    public void eat();

    public void travel();

    // JDK 1.8 以后，接口里可以有静态方法和方法体了。
    public static void printName() {
        System.out.println("静态方法: " + name);
    }

    // 接口允许包含具体实现的方法，该方法称为"默认方法"，默认方法使用 default 关键字修饰
    public default void printName2() {
        System.out.println("默认方法: " + name);
    }

    // 允许将方法定义为 private，使得某些复用的代码不会把方法暴露出去

    private void printName3() {
        System.out.println("通过默认方法printName4调用私有方法printName3: " + name);
    }

    public default void printName4() {
        printName3();
    }
}
