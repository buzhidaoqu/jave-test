package com.example.springmybatisplus.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * 业务调用方：模拟"下单服务"需要查用户。
 * 重点：它只依赖 UserService 接口，完全不知道背后是 Db 还是 Api。
 *
 * 注意：因为 UserService 现在有两个实现（Db / Api），
 * 直接 @Autowired 会报 "找到多个候选 Bean" 的错，
 * 所以这里用 @Qualifier 指定用哪一个（名字 = 实现类首字母小写）。
 */
@Service
public class OrderService {

    // 变量名 myUserService 随意；真正决定注入谁的是 @Qualifier 的名字
    @Autowired
    @Qualifier("dbUserServiceImpl")
    private UserService myUserService;

    public void showUser(Long id) {
        // 调用接口方法，运行时实际执行的是 dbUserServiceImpl 里的代码
        System.out.println(myUserService.getById(id));
    }
}
