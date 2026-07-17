package com.example.pubby;

// ========== 父类 Person ==========
class Person {
    String name;
    int age;

    // 父类无参构造方法
    public Person() {
        this.name = "Unknown";
        this.age = 0;
        System.out.println("Person 无参构造方法被调用");
    }

    // 父类单参数构造方法
    public Person(String name) {
        this.name = name;
        this.age = 0;
        System.out.println("Person 单参数构造方法: " + name);
    }

    // 父类双参数构造方法
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person 双参数构造方法: " + name + ", " + age);
    }
}

// ========== 子类 Student ==========
class Student extends Person {
    String school;
    int grade;

    // 子类无参构造方法
    public Student() {
        // super(); // 隐式调用父类无参构造方法（编译器自动添加）
        System.out.println("Student 无参构造方法被调用");
    }

    // 子类单参数构造方法 - 调用父类单参数构造方法
    public Student(String name) {
        super(name); // 显式调用父类单参数构造方法
        this.school = "Unknown";
        System.out.println("Student 单参数构造方法: " + name);
    }

    // 子类三参数构造方法 - 调用父类双参数构造方法
    public Student(String name, int age, String school) {
        super(name, age); // 显式调用父类双参数构造方法
        this.school = school;
        System.out.println("Student 三参数构造方法: " + name + ", " + age + ", " + school);
    }

    // 子类四参数构造方法
    public Student(String name, int age, String school, int grade) {
        super(name, age); // 调用父类构造方法
        this.school = school;
        this.grade = grade;
        System.out.println("Student 四参数构造方法: " + name + ", " + age + ", " + school + ", " + grade);
    }
}

public class ConstructorTest {
    public static void main(String[] args) {
        // System.out.println("=== 示例1: 子类无参构造（隐式调用父类无参）===");
        // Student s1 = new Student();

        System.out.println("\n=== 示例2: 子类单参数构造（调用父类单参数）===");
        Student s2 = new Student("张三");
        System.out.println(s2.name);
        // System.out.println("\n=== 示例3: 子类三参数构造（调用父类双参数）===");
        // Student s3 = new Student("李四", 18, "清华大学");

        // System.out.println("\n=== 示例4: 子类四参数构造（调用父类双参数）===");
        // Student s4 = new Student("王五", 20, "北京大学", 3);
    }
}