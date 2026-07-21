package com.example.classdemo.extendsClass;

class Animal {
    static int id = 0;

    void eat() {
        System.out.println("animal : eat");
    }
}

class Dog extends Animal {
    static int id = 4;

    void eat() {
        System.out.println("dog : eat");
    }

    void eatTest() {
        this.eat(); // this 调用自己的方法
        super.eat(); // super 调用父类方法
    }
}

public class Test {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.eat();
        Dog d = new Dog();
        Dog.id = 1001;
        System.out.println(Dog.id);
        System.out.println(Animal.id);
        d.eatTest();
    }
}