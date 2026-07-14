package com.example.pubby;

class MyOtherClass {
    public static void main(String[] args) {
        MyClass parent = new MyClass();
        MyChildClass child = new MyChildClass();
        parent.display();
        child.display();

        System.out.println(parent.getFormat2());
        System.out.println(child.getFormat2());

    }
}
