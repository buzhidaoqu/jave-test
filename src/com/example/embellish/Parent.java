package com.example.embellish;

public class Parent {
    public String pub = "public变量"; // 所有地方能访问
    protected String pro = "protected变量"; // 同包+子类能访问
    String def = "默认变量"; // 仅同包能访问
    private String pri = "private变量"; // 仅Parent类能访问

    public void pubMethod() {
        System.out.println(pub);
    }

    protected void proMethod() {
    }

    void defMethod() {
    }

    private void priMethod() {
    }
}
