package com.example.springmybatisplus.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.springmybatisplus.common.Result;
import com.example.springmybatisplus.entity.User;
import com.example.springmybatisplus.mapper.UserMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * SpringMVC 实操：把已有的 UserMapper 暴露成 HTTP 接口。
 * 对照文档 11. SpringMVC 入门.md 第七节。
 *
 * 启动后访问：
 *   GET  http://localhost:8080/users          → 用户列表
 *   GET  http://localhost:8080/users/1        → id=1 的用户
 *   GET  http://localhost:8080/users/search?age=18   → 按年龄过滤（@RequestParam）
 *   POST http://localhost:8080/users          → 新增（@RequestBody 传 JSON）
 *   PUT  http://localhost:8080/users/1        → 修改
 *   DELETE http://localhost:8080/users/1      → 演示抛异常走全局处理
 */
@RestController
@RequestMapping("/users")
public class UserController {

    @Resource
    private UserMapper userMapper;

    // 1) 列表查询：对应 @GetMapping，无参
    @GetMapping
    public Result<List<User>> list() {
        List<User> users = userMapper.selectList(null);
        return Result.success(users);
    }

    // 2) 路径参数：@PathVariable  → GET /users/1
    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable("id") Integer id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new IllegalArgumentException("用户不存在：id=" + id);
        }
        return Result.success(user);
    }

    // 3) 查询串参数：@RequestParam  → GET /users/search?age=18
    @GetMapping("/search")
    public Result<List<User>> searchByAge(@RequestParam(required = false) Integer age) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        if (age != null) {
            wrapper.eq(User::getAge, age);
        }
        return Result.success(userMapper.selectList(wrapper));
    }

    // 4) 请求体 JSON：@RequestBody  → POST /users  前端传 {"name":"张三","age":18,...}
    @PostMapping
    public Result<User> add(@RequestBody User user) {
        if (user.getName() == null || user.getName().isBlank()) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        userMapper.insert(user);          // 插入后 id 自增回填到 user.getId()
        return Result.success(user);      // 前端能拿到带 id 的新用户
    }

    // 5) 修改：@PutMapping + @PathVariable
    @PutMapping("/{id}")
    public Result<User> update(@PathVariable("id") Integer id, @RequestBody User user) {
        user.setId(id);
        userMapper.updateById(user);
        return Result.success(user);
    }

    // 6) 删除：演示异常 → 被 GlobalExceptionHandler 兜成统一错误结构
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable("id") Integer id) {
        throw new UnsupportedOperationException("删除接口暂未开放（演示全局异常处理）");
    }
}
