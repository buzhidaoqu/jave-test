package com.example.other;

import com.example.embellish.Parent;

public class ChildInOtherPackage extends Parent {
    void test() {
        System.out.println(pub); // ✅ public全局可访问
        System.out.println(pro); // ✅ protected对子孙开放
        // System.out.println(def); // ❌ 默认仅同包可访问
        // System.out.println(pri); // ❌ 私有不可访问
    }
}
