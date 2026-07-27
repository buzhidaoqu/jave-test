package com.example.high;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class SerializableTest implements Serializable {
    public String name;

    public static void main(String[] args) {
        SerializableTest serializableTest = new SerializableTest();
        serializableTest.test1();
    }

    public void test1() {
        SerializableTest obj = new SerializableTest();
        obj.name = "jizhe";
        SerializableTest copyobj = null;
        try {
            // 序列化对象
            FileOutputStream fileOut = new FileOutputStream("src/staticobject.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(obj);
            out.close();
            fileOut.close();

            // 反序列化对象
            FileInputStream fileIn = new FileInputStream("src/staticobject.ser");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            copyobj = (SerializableTest) in.readObject();
            in.close();
            fileIn.close();
            System.out.println(copyobj.name);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
