package com.example.classdemo.enumDemo;

enum Color {
    RED, GREEN, BLUE; // 每个都是实例

    String name;

    // 构造函数
    private Color() {
        System.out.println("Constructor called for : " + this.toString());
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        System.out.println(
                "getName: " + name);
        return name;
    }

    // abstract void setColorInfo();
}

public class MyClass {
    public static void main(String[] args) {
        MyClass myClass = new MyClass();
        // myClass.test1();
        // myClass.test2();
        myClass.test3();
    }

    public void test1() {
        for (Color myVar : Color.values()) {
            System.out.println(myVar);
        }
    }

    public void test2() {
        Color myVar = Color.RED;
        switch (myVar) {
            case RED:
                System.out.println("红色");
                break;
            case GREEN:
                System.out.println("绿色");
                break;
            case BLUE:
                System.out.println("蓝色");
                break;
        }
    }

    public void test3() {
        // 调用 values()
        Color[] arr = Color.values();
        // 迭代枚举
        for (Color col : arr) {
            // 查看索引
            System.out.println(col + " at index " + col.ordinal());
        }

        Color myVar = Color.valueOf("RED");
        System.out.println(myVar.ordinal());

        myVar.setName("小红");
        myVar.getName();

    }
}
