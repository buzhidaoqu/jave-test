package com.example.embellish;

public class ChildInSamePackage extends Parent {
    public static void main(String[] args) {
        // 创建实例
        ChildInSamePackage child = new ChildInSamePackage();
        // 通过实例调用 test() 方法
        child.test();
    }

    void test() {
        System.out.println(pub); // ✅
        System.out.println(pro); // ✅
        System.out.println(def); // ✅
        // System.out.println(pri); // ❌ 私有变量不可访问
    }
}
