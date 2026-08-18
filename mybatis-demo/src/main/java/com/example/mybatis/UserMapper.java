package com.example.mybatis;

import java.util.List;
import java.util.Map;

public interface UserMapper {
    List<User> findAll();

    User findById(Integer id);

    int insert(User user);

    int update(User user);

    int deleteById(Integer id);

    // ===== 动态 SQL 示例 =====

    /**
     * if 元素：多条件可选筛选（name / email / age 传了才拼）
     */
    List<User> searchByIf(Map<String, Object> params);

    /**
     * choose/when/otherwise 元素：多选一（优先 name，其次 email，都没有查 ACTIVE）
     */
    List<User> searchByChoose(Map<String, Object> params);

    /**
     * foreach 元素：按 id 列表批量查询 IN (...)
     */
    List<User> findByIds(List<Integer> ids);
}
