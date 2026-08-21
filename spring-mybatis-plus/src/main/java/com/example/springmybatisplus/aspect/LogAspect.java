package com.example.springmybatisplus.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * 日志切面示例。
 * 关键点：
 *  - @Aspect   声明这是切面（AOP 的"横切逻辑"载体）
 *  - @Component 交给我们学过的 Spring 容器管理，否则切面不生效
 *  - 你【不需要】在任何地方手动调用它，AOP 会在匹配的方法执行前后自动插入
 */
@Aspect
@Component
public class LogAspect {

    // 切点：拦截 service 包（含子包）下所有类的所有方法
    @Pointcut("execution(* com.example.springmybatisplus.service..*(..))")
    public void serviceMethods() { }

    // 前置通知：引用上面定义的切点，方法执行【前】自动打印日志
    @Before("serviceMethods()")
    public void logBefore(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        System.out.println("【AOP-Before】" + className + "." + methodName + "() 即将执行");
    }

    // 后置通知：方法执行【后】（无论成败）打印
    @After("serviceMethods()")
    public void logAfter(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("【AOP-After】" + methodName + "() 执行结束");
    }
}
