package com.example.springmybatisplus.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springmybatisplus.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper   // 交给 Spring 管理，自动生成代理实现
// 继承 BaseMapper<User>：单表 CRUD（insert/selectById/selectList/updateById/deleteById...）全部白送，不用写任何方法、也不用写 XML
public interface UserMapper extends BaseMapper<User> {
    // 什么都不用写，单表 CRUD 全有了
}
