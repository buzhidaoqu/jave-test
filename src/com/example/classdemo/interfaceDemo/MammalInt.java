package com.example.classdemo.interfaceDemo;

public class MammalInt implements Animal {

    public static void main(String args[]) {
        MammalInt m = new MammalInt();
        m.eat();
        m.travel();
        Animal.printName();
        m.printName2();
        m.printName4();
    }

    public void eat() {
        System.out.println("Mammal eats");
    }

    public void travel() {
        System.out.println("Mammal travels");
    }

    public String getName() {
        return name;
    }
}
