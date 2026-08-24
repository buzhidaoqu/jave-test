package com.example.springmybatisplus.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.springmybatisplus.common.PagesResult;
import com.example.springmybatisplus.common.Results;
import com.example.springmybatisplus.entity.Users;
import com.example.springmybatisplus.service.UsersBizService;
import com.example.springmybatisplus.dto.UsersSaveDTO;
import com.example.springmybatisplus.vo.UsersVO;

import jakarta.annotation.Resource;

@RestController
@RequestMapping("/users")
public class UsersApiController {

    @Resource
    private UsersBizService usersBizService;

    // 获取用户列表，根据分页获取 /list?page=1&size=10
    @GetMapping("/list")
    public Results<PagesResult<UsersVO>> list(@RequestParam(value = "page", defaultValue = "1") long current,
            @RequestParam(value = "size", defaultValue = "10") long size) {

        PagesResult<UsersVO> pagesResult = usersBizService.pageUsers(current, size);

        return Results.success(pagesResult);
    }

    // 添加用户，用户入参控制为 UsersSaveDTO 类型

    @PostMapping("/add")
    public Results<UsersVO> addUser(@RequestBody UsersSaveDTO users) {
        UsersVO vo = usersBizService.addUser(users);

        return Results.success(vo);
    }
}
