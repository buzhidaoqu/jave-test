package com.example.high;

import java.util.HashMap;

public class HashMapTest {
    public static void main(String[] args) {
        HashMapTest hashMapTest = new HashMapTest();
        // hashMapTest.test1();
        // hashMapTest.test2();
        hashMapTest.test3();

    }

    public void test1() {
        HashMap<Integer, String> Sites = new HashMap<Integer, String>();
        // 添加键值对
        Sites.put(1, "Google");
        Sites.put(2, "Runoob");
        Sites.put(3, "Taobao");
        Sites.put(4, "Zhihu");
        System.out.println(Sites.get(3)); // 访问元素
        Sites.remove(1); // 删除元素，删除成功返回 true，否则为 false
        System.out.println(Sites);

        Sites.clear(); // 删除集合中所有元素可
        System.out.println(Sites);
    }

    public void test2() {
        HashMap<Integer, String> Sites = new HashMap<Integer, String>();
        Sites.put(1, "Google");
        Sites.put(2, "Runoob");
        Sites.put(3, "Taobao");
        Sites.put(4, "Zhihu");
        // 输出 key 和 value
        for (Integer key : Sites.keySet()) {
            System.out.println(key + " -> " + Sites.get(key));
        }
        // 输出 value
        for (String value : Sites.values()) {
            System.out.print(value + " ");
        }
    }

    public void test3() {
        HashMap<String, Integer> prices = new HashMap<String, Integer>();
        // 往 HashMap 插入映射
        prices.put("Shoes", 200);
        prices.put("Bag", 300);
        prices.put("Pant", 150);
        System.out.println(prices);
        prices.put("Bag", 400);
        System.out.println(prices);
    }
}
