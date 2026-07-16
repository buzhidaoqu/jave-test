package com.example.pubby;

class MyChildClass extends MyClass {
    public int getX() {

        return this.x;
    }

    protected String getFormat2() {
        this.format2 = "MyChildClass2";
        return this.format2;
    }

    // @Override
    // void abstractMethod() {
    // System.out.println("MyChildClass abstractMethod implemented");
    // }
}
