package com.example.springmybatisplus.service;

/**
 * 用户服务接口（"合同"）。
 * 只声明方法签名，不写具体实现。
 * 业务代码只依赖这个接口，不依赖任何具体实现类。
 */
public interface UserService {

    /**
     * 根据用户 id 查用户。
     * 注意：方法签名固定，换实现时【不】改这里。
     */
    String getById(Long id);
}
