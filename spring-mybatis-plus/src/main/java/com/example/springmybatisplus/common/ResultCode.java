package com.example.springmybatisplus.common;

/**
 * 统一响应状态码枚举。
 * 所有接口的 code 都必须从这里取，禁止在业务代码里写魔法数字（0/1/500）。
 * 设计：40xxx = 客户端问题，50xxx = 服务端问题，便于扩展。
 * 对应文档 13. 接口规范与统一响应.md 第三节。
 */
public enum ResultCode {
    SUCCESS(0, "成功"),
    PARAM_ERROR(40001, "参数校验失败"),
    UNAUTHORIZED(40100, "未登录或Token失效"),
    FORBIDDEN(40300, "无权限"),
    NOT_FOUND(40400, "资源不存在"),
    ERROR(50000, "服务器内部错误");

    private final int code;
    private final String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
