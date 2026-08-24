package com.example.springmybatisplus.common;

public class Results<T> {
    private int code;
    private String message;
    private T data;

    public static <T> Results<T> success(T data) {
        Results<T> r = new Results<>();
        r.code = 0;
        r.message = "success";
        r.data = data;
        return r;
    }

    public static <T> Results<T> error(String message) {
        Results<T> r = new Results<>();
        r.code = 1;
        r.message = message;
        return r;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
