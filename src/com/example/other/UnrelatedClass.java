package com.example.other;

import com.example.embellish.Parent;

public class UnrelatedClass {
    void test() {
        Parent parent = new Parent();
        System.out.println(parent.pub); // ✅ public全局可访问
        // System.out.println(parent.pro); // ❌ protected对子孙开放
        // System.out.println(parent.def); // ❌ 默认仅同包可访问
        // System.out.println(parent.pri); // ❌ 私有不可访问
    }
}
