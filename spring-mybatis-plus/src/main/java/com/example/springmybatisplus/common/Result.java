package com.example.springmybatisplus.common;

/**
 * 统一响应体：所有接口返回同一结构，方便前端统一处理。
 * 对应文档 11. SpringMVC 入门.md 第五节。
 */
public class Result<T> {
    private int code; // 0=成功，非0=失败
    private String message;
    private T data;

    public static <T> Result<T> success(T data) {

        return build(ResultCode.SUCCESS, data);
    }

    public static <T> Result<T> fail(ResultCode rc) {
        Result<T> r = build(rc, null);
        return r;
    }

    // 自定义报错信息
    public static <T> Result<T> fail(ResultCode rc, String message) {
        Result<T> r = build(rc, null);
        r.message = message;
        return r;
    }

    public static <T> Result<T> error(String message) {
        Result<T> r = new Result<>();
        r.code = 1;
        r.message = message;
        return r;
    }

    public static <T> Result<T> build(ResultCode rc, T data) {
        Result<T> r = new Result<>();
        r.code = rc.getCode();
        r.message = rc.getMessage();
        r.data = data;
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
