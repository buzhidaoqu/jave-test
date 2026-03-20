package com.example.noembellish;

// final类：不能被继承
final class FinalClass {

}
// class SubClass extends FinalClass {} // ❌ 编译报错

class Parent {
    // final方法：子类不能重写
    public final void finalMethod() {
        System.out.println("这是final方法");
    }
}

class Child extends Parent {
    // @Override
    // public void finalMethod() {} // ❌ 编译报错，不能重写final方法
}