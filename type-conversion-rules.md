# Java 类型转换规则详解

## 一、类型转换概述

在 Java 中，类型转换分为两种：

| 转换类型                 | 特点               | 语法              | 风险              |
| ------------------------ | ------------------ | ----------------- | ----------------- |
| **默认转换**（隐式转换） | 自动进行，无需声明 | 直接赋值          | 无风险            |
| **强制转换**（显式转换） | 需要显式声明       | `(目标类型) 变量` | 可能丢失精度/溢出 |

---

## 二、默认转换（自动类型转换）

### 转换规则

```
byte → short → int → long → float → double
        ↑
      char
```

### 转换条件

1. **类型兼容**：两种类型必须都是数值类型（byte, short, int, long, float, double, char）
2. **范围扩大**：目标类型的取值范围大于源类型

### 示例代码

```java
public class AutoConversion {
    public static void main(String[] args) {
        // 1. byte → int
        byte b = 10;
        int i = b;  // ✅ 自动转换

        // 2. int → long
        int num = 100;
        long bigNum = num;  // ✅ 自动转换

        // 3. float → double
        float f = 3.14f;
        double d = f;  // ✅ 自动转换

        // 4. char → int（字符的 ASCII 码）
        char c = 'A';
        int ascii = c;  // ascii = 65
    }
}
```

### 转换优先级表

| 源类型 | 可自动转换到                    |
| ------ | ------------------------------- |
| byte   | short, int, long, float, double |
| short  | int, long, float, double        |
| int    | long, float, double             |
| long   | float, double                   |
| float  | double                          |
| char   | int, long, float, double        |

---

## 三、强制转换（显式类型转换）

### 语法格式

```java
目标类型 变量名 = (目标类型) 源变量;
```

### 适用场景

1. 从**大类型转换到小类型**
2. 数值类型转换为字符类型

### 示例代码

```java
public class ExplicitConversion {
    public static void main(String[] args) {
        // 1. double → int（丢失小数部分）
        double pi = 3.14159;
        int num = (int) pi;  // num = 3

        // 2. long → int（可能溢出）
        long bigNum = 1234567890L;
        int smallNum = (int) bigNum;

        // 3. int → byte（截断高位）
        int value = 300;
        byte b = (byte) value;  // b = 44（300 % 256 = 44）

        // 4. double → char
        double d = 65.0;
        char c = (char) d;  // c = 'A'
    }
}
```

### 注意事项

| 风险类型     | 说明                     | 示例                |
| ------------ | ------------------------ | ------------------- |
| **精度丢失** | 浮点转整数会丢失小数部分 | `(int) 3.99` → `3`  |
| **溢出风险** | 大类型转小类型可能溢出   | `(byte) 300` → `44` |
| **截断处理** | 超出范围时按模运算处理   | `(byte) 256` → `0`  |

---

## 四、引用类型转换

### 1. 向上转型（自动转换）

**规则**：子类类型可以自动转换为父类类型

```java
class Animal {}
class Dog extends Animal {}

public class Upcasting {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Animal animal = dog;  // ✅ 自动向上转型
    }
}
```

### 2. 向下转型（强制转换）

**规则**：父类类型转换为子类类型需要显式声明

```java
public class Downcasting {
    public static void main(String[] args) {
        Animal animal = new Dog();

        // ✅ 正确：实际类型是 Dog
        Dog dog = (Dog) animal;

        // ❌ 错误：运行时抛出 ClassCastException
        Animal cat = new Animal();
        Dog wrongDog = (Dog) cat;
    }
}
```

### 安全的向下转型（使用 instanceof）

```java
public class SafeDowncasting {
    public static void main(String[] args) {
        Animal animal = new Dog();

        if (animal instanceof Dog) {
            Dog dog = (Dog) animal;  // ✅ 安全转换
            dog.bark();
        }
    }
}
```

---

## 五、类型转换示例对比

### 数值类型转换

```java
public class ConversionExamples {
    public static void main(String[] args) {
        // 默认转换（安全）
        byte b = 10;
        int i = b;
        System.out.println("byte转int: " + i);  // 输出: 10

        // 强制转换（需谨慎）
        double pi = 3.14;
        int num = (int) pi;
        System.out.println("double转int: " + num);  // 输出: 3

        // 溢出示例
        long maxInt = 2147483648L;  // 超过 int 最大值
        int overflow = (int) maxInt;
        System.out.println("溢出结果: " + overflow);  // 输出: -2147483648
    }
}
```

---

## 六、总结表格

### 数值类型转换

| 转换方向 | 是否自动 | 语法         | 风险          |
| -------- | -------- | ------------ | ------------- |
| 小 → 大  | ✅ 自动  | 直接赋值     | 无风险        |
| 大 → 小  | ❌ 强制  | `(类型)变量` | 精度丢失/溢出 |

### 引用类型转换

| 转换方向    | 是否自动 | 语法         | 风险                      |
| ----------- | -------- | ------------ | ------------------------- |
| 子类 → 父类 | ✅ 自动  | 直接赋值     | 无风险                    |
| 父类 → 子类 | ❌ 强制  | `(类型)变量` | 可能抛 ClassCastException |

### 核心原则

1. **默认转换**：只能从小类型转到兼容的大类型
2. **强制转换**：需要显式声明，可能有精度损失
3. **引用类型**：向上自动，向下强制（建议用 instanceof 检查）
4. **优先使用自动转换**：避免不必要的强制转换

---

## 七、常见错误

### 错误1：试图将大类型自动转换为小类型

```java
int i = 100;
byte b = i;  // ❌ 编译错误：需要强制转换
```

### 错误2：无意义的强制转换

```java
int i = 10;
long l = (long) i;  // ✅ 可以，但没必要（自动转换即可）
```

### 错误3：不安全的向下转型

```java
Animal animal = new Cat();
Dog dog = (Dog) animal;  // ❌ 运行时抛出 ClassCastException
```

---

## 八、最佳实践

1. **避免不必要的强制转换**：优先使用自动转换
2. **转换前检查范围**：特别是大类型转小类型时
3. **向下转型前使用 instanceof**：确保类型兼容
4. **注意浮点数精度**：浮点转整数会截断小数部分
5. **使用包装类的转换方法**：如 `Integer.parseInt()`、`Double.valueOf()`
