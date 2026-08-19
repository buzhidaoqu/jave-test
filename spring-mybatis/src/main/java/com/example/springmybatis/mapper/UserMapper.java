package com.example.springmybatis.mapper;

import com.example.springmybatis.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper   // 关键：交给 Spring 管理，自动生成代理实现
public interface UserMapper {

    // 基础查询
    List<User> findAll();

    User findById(@Param("id") Integer id);

    int insert(User user);

    // 动态 SQL 示例：if 多条件可选筛选
    List<User> searchByIf(Map<String, Object> params);
}
