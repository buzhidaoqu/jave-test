package com.example.mybatis;

import java.util.List;

public interface UserMapper {
    List<User> findAll();
    User findById(Integer id);
    int insert(User user);
    int update(User user);
    int deleteById(Integer id);
}
