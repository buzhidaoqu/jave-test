package com.example.other;

import com.example.embellish.Parent;

/**
 * 演示 protected 在不同包中的访问规则
 */
public class ProtectedDemo extends Parent {

    public static void main(String[] args) {
        ProtectedDemo child = new ProtectedDemo();

        // ========== 子类访问自己继承的 protected 成员 ==========
        System.out.println("--- 子类访问自己继承的成员 ---");
        System.out.println(child.pro); // ✅ 可以访问自己继承的 protected 变量
        child.proMethod(); // ✅ 可以调用自己继承的 protected 方法

        // ========== 子类访问父类实例的 protected 成员 ==========
        System.out.println("\n--- 子类访问父类实例的成员 ---");
        Parent parent = new Parent();
        // System.out.println(parent.pro); // ❌ 不能直接访问父类实例的 protected 变量
        // parent.proMethod(); // ❌ 不能直接调用父类实例的 protected 方法

        // ========== 验证继承关系 ==========
        System.out.println("\n--- 验证继承关系 ---");
        // 通过子类方法间接访问继承的 protected 成员
        child.testInherit();
    }

    void testInherit() {
        // 在子类内部，可以直接访问继承的 protected 成员
        System.out.println("子类内部访问继承的 pro: " + pro);
        System.out.println("子类内部调用继承的 proMethod()");
        proMethod();
    }
}