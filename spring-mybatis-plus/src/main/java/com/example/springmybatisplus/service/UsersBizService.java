package com.example.springmybatisplus.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.springmybatisplus.common.PagesResult;

import com.example.springmybatisplus.entity.Users;
import com.example.springmybatisplus.dto.UsersSaveDTO;
import com.example.springmybatisplus.vo.UsersVO;

public interface UsersBizService extends IService<Users> {

    // 定义自己的业务方法

    // 1. 新增用户
    UsersVO addUser(UsersSaveDTO user);

    // 2.分页查询用户
    PagesResult<UsersVO> pageUsers(long current, long size);

    // 3. 登录校验：手机号 + 密码正确返回用户，否则返回 null
    Users checkLogin(String phone, String password);

}
