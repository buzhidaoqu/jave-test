package com.example.springmybatisplus.controller;

import com.example.springmybatisplus.common.PageResult;
import com.example.springmybatisplus.common.Result;
import com.example.springmybatisplus.entity.User;
import com.example.springmybatisplus.service.UserBizService;
import com.example.springmybatisplus.vo.UserSaveDTO;
import com.example.springmybatisplus.vo.UserVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * 规范写法示例 Controller（与原有 UserController 示例共存，互不干扰）。
 * 特点：
 *   1) 只调 Service（UserBizService），不直接碰 Mapper
 *   2) 入参用 DTO、出参用 VO、落库用 Entity（三层分离）
 *   3) 统一返回 Result，分页用 PageResult
 *
 * 访问示例：
 *   GET  http://localhost:8080/api/users/page?current=1&size=10
 *   POST http://localhost:8080/api/users         body: {"name":"李四","age":20,"email":"a@b.com"}
 */
@RestController
@RequestMapping("/api/users")
public class UserApiController {

    @Resource
    private UserBizService userBizService;

    // 分页：返回 PageResult<UserVO>（脱敏 + 总条数）
    @GetMapping("/page")
    public Result<PageResult<UserVO>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size) {
        return Result.success(userBizService.pageUsers(current, size));
    }

    // 新增：DTO 入参 → Entity 落库（在 Service 里完成转换与校验）
    @PostMapping
    public Result<UserVO> add(@RequestBody UserSaveDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setAge(dto.getAge());
        user.setEmail(dto.getEmail());

        User saved = userBizService.addUser(user);

        UserVO vo = new UserVO();
        vo.setId(saved.getId());
        vo.setName(saved.getName());
        vo.setAge(saved.getAge());
        return Result.success(vo);
    }
}
