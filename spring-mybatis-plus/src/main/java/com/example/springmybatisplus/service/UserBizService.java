package com.example.springmybatisplus.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.springmybatisplus.common.PageResult;
import com.example.springmybatisplus.entity.User;
import com.example.springmybatisplus.vo.UserVO;

/**
 * 规范写法示例（与原有的 UserService 解耦示例互不干扰）。
 * 继承 MP 的 IService<User>：白嫖单表 CRUD（save/getById/list/page/updateById...），
 * 自己只加业务方法。
 */
public interface UserBizService extends IService<User> {

    /** 新增用户（DTO 入参已在 Controller 转成 Entity，这里只落库 + 业务校验） */
    User addUser(User user);

    /** 分页查询用户（返回脱敏后的 VO 分页结构） */
    PageResult<UserVO> pageUsers(long current, long size);
}
