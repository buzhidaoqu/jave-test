package com.example.springmybatisplus.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springmybatisplus.common.PageResult;
import com.example.springmybatisplus.entity.User;
import com.example.springmybatisplus.mapper.UserMapper;
import com.example.springmybatisplus.vo.UserVO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 规范写法示例：继承 ServiceImpl，直接拥有 IService 的所有现成方法
 * （getById / list / save / updateById / page ...），不用自己写。
 */
@Service
public class UserBizServiceImpl extends ServiceImpl<UserMapper, User> implements UserBizService {

    @Override
    public User addUser(User user) {
        if (user.getName() == null || user.getName().isBlank()) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        if (user.getStatus() == null) {
            user.setStatus("ACTIVE");   // 状态由后端定，前端不能传
        }
        // save 是 IService 提供的，底层调 baseMapper.insert
        save(user);
        return user;
    }

    @Override
    public PageResult<UserVO> pageUsers(long current, long size) {
        // page() 是 IService 提供的，分页 SQL 由 PaginationInnerInterceptor 自动加
        IPage<User> page = page(new Page<>(current, size), new LambdaQueryWrapper<>());

        // Entity → VO（脱敏，不暴露 email/status）
        List<UserVO> voList = page.getRecords().stream().map(u -> {
            UserVO vo = new UserVO();
            vo.setId(u.getId());
            vo.setName(u.getName());
            vo.setAge(u.getAge());
            return vo;
        }).toList();

        // 包成分页结构返回
        PageResult<UserVO> result = new PageResult<>();
        result.setCurrent(page.getCurrent());
        result.setSize(page.getSize());
        result.setTotal(page.getTotal());
        result.setPages(page.getPages());
        result.setRecords(voList);
        return result;
    }
}
