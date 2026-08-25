package com.example.springmybatisplus.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springmybatisplus.common.PagesResult;
import com.example.springmybatisplus.entity.Users;
import com.example.springmybatisplus.convert.UsersConverter;
import com.example.springmybatisplus.mapper.UsersMapper;
import com.example.springmybatisplus.dto.UsersSaveDTO;
import com.example.springmybatisplus.vo.UsersVO;

@Service
public class UsersBizServiceImpl extends ServiceImpl<UsersMapper, Users> implements UsersBizService {

    @Override
    public UsersVO addUser(UsersSaveDTO users) {
        Users user = new Users();
        user.setName(users.getName());
        user.setAge(users.getAge());
        user.setEmail(users.getEmail());
        // 用户名校验交给 @Valid（在 DTO 字段上声明），这里保留后端兜底的业务规则
        if (user.getName() == null || user.getName().isBlank()) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        if (user.getStatus() == null) {
            user.setStatus("ACTIVE"); // 状态由后端定，前端不能传
        }
        // save 是 IService 提供的，底层调 baseMapper.insert
        save(user);

        // MapStruct 自动把 Users → UsersVO，字段同步（加了 email 也不会漏）
        return UsersConverter.INSTANCE.toVO(user);
    }

    @Override
    public PagesResult<UsersVO> pageUsers(long current, long size) {
        IPage<Users> page = page(new Page<>(current, size), new LambdaQueryWrapper<>());

        // 一行搞定 List<Users> → List<UsersVO>，不用手写 stream().map()
        List<UsersVO> voList = UsersConverter.INSTANCE.toVOList(page.getRecords());

        PagesResult<UsersVO> result = new PagesResult<>();
        result.setCurrent(page.getCurrent());
        result.setSize(page.getSize());
        result.setTotal(page.getTotal());
        result.setPages(page.getPages());
        result.setRecords(voList);
        return result;
    }

}
