package com.example.springmybatisplus.common;

/**
 * 统一响应体：所有接口返回同一结构 { code, message, data }。
 * code/message 统一从 ResultCode 枚举取，禁止散落魔法数字。
 * 对应文档 13. 接口规范与统一响应.md。
 */
public class Results<T> {
    private int code;
    private String message;
    private T data;

    /** 成功：只传 data，code/message 取 SUCCESS */
    public static <T> Results<T> success(T data) {
        return build(ResultCode.SUCCESS, data);
    }

    /** 失败：传枚举，code/message 一起带（如 UNAUTHORIZED） */
    public static <T> Results<T> fail(ResultCode rc) {
        return build(rc, null);
    }

    /** 失败：枚举 + 自定义消息（覆盖默认 msg，如"用户名已存在"） */
    public static <T> Results<T> fail(ResultCode rc, String msg) {
        Results<T> r = build(rc, null);
        r.message = msg;
        return r;
    }

    private static <T> Results<T> build(ResultCode rc, T data) {
        Results<T> r = new Results<>();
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
