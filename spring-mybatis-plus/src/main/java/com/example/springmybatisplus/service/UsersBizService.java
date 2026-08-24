package com.example.springmybatisplus.service;

import org.springframework.stereotype.Service;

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

}
