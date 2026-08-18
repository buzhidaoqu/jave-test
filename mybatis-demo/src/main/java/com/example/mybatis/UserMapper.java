package com.example.mybatis;

import java.util.List;
import java.util.Map;

public interface UserMapper {
    // ===== 原有基础方法 =====
    List<User> findAll();

    User findById(Integer id);

    int insert(User user);

    int update(User user);

    int deleteById(Integer id);

    // ===== 原有动态 SQL 示例 =====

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

    // ===== 新增一对多关联查询 =====

    /**
     * 一对多关联查询：查出用户，并把该用户下的所有订单一起查出来。
     * 结果通过 UserMapper.xml 里的 resultMap="userMap" 映射，
     * 多个订单会被 MyBatis 自动归并到 User.orders 这个 List 里。
     */
    User findUserWithOrders(Integer id);
}
