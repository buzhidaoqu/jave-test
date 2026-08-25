package com.example.springmybatisplus.common;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器：拦截所有 @RestController 抛出的异常，统一返回 Result 结构。
 * 对应文档 11. SpringMVC 入门.md 第六节。
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 接住 @Valid 参数校验失败（DTO 字段注解不通过）
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleValid(MethodArgumentNotValidException e) {
        FieldError fieldError = e.getBindingResult().getFieldError();
        String msg = fieldError != null ? fieldError.getDefaultMessage() : "参数校验失败";
        return Result.error(msg);
    }

    // 参数非法等已知业务异常
    @ExceptionHandler(IllegalArgumentException.class)
    public Result<Void> handleIllegal(IllegalArgumentException e) {
        return Result.error(e.getMessage());
    }

    // 兜底：其余所有异常
    @ExceptionHandler(Exception.class)
    public Result<Void> handleAll(Exception e) {
        return Result.error("系统错误：" + e.getMessage());
    }
}
