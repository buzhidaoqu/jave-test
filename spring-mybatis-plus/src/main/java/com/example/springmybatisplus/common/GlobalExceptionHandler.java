package com.example.springmybatisplus.common;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器：拦截所有 @RestController 抛出的异常，统一返回 Results 结构。
 * 用 ResultCode 枚举管理 code，和正常返回接口的外壳保持一致。
 * 对应文档 13. 接口规范与统一响应.md 第七节。
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 接住 @Valid 参数校验失败（DTO 字段注解不通过）
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Results<Void> handleValid(MethodArgumentNotValidException e) {
        FieldError fieldError = e.getBindingResult().getFieldError();
        String msg = fieldError != null ? fieldError.getDefaultMessage() : "参数校验失败";
        return Results.fail(ResultCode.PARAM_ERROR, msg);
    }

    // 参数非法等已知业务异常
    @ExceptionHandler(IllegalArgumentException.class)
    public Results<Void> handleIllegal(IllegalArgumentException e) {
        return Results.fail(ResultCode.PARAM_ERROR, e.getMessage());
    }

    // 兜底：其余所有异常
    @ExceptionHandler(Exception.class)
    public Results<Void> handleAll(Exception e) {
        return Results.fail(ResultCode.ERROR, "系统错误：" + e.getMessage());
    }
}
