package com.example.springmybatisplus.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;

import com.example.springmybatisplus.common.PagesResult;
import com.example.springmybatisplus.common.Results;
import com.example.springmybatisplus.service.UsersBizService;
import com.example.springmybatisplus.dto.UsersSaveDTO;
import com.example.springmybatisplus.vo.UsersVO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "用户管理", description = "增删改查接口")
@RestController
@RequestMapping("/users")
public class UsersApiController {

    @Resource
    private UsersBizService usersBizService;

    // 获取用户列表，根据分页获取 /list?page=1&size=10
    @Operation(summary = "分页查询用户", description = "current=第几页, size=每页条数")
    @GetMapping("/list")
    public Results<PagesResult<UsersVO>> list(
            @Parameter(description = "当前页", example = "1") @RequestParam(value = "page", defaultValue = "1") long current,
            @Parameter(description = "每页大小", example = "10") @RequestParam(value = "size", defaultValue = "10") long size) {

        PagesResult<UsersVO> pagesResult = usersBizService.pageUsers(current, size);

        return Results.success(pagesResult);
    }

    // 添加用户，用户入参控制为 UsersSaveDTO 类型
    @Operation(summary = "新增用户")
    @PostMapping("/add")
    public Results<UsersVO> addUser(@Valid @RequestBody UsersSaveDTO users) {
        UsersVO vo = usersBizService.addUser(users);

        return Results.success(vo);
    }
}
