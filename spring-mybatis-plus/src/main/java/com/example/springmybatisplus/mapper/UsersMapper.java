package com.example.springmybatisplus.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springmybatisplus.entity.UserOrderVO;
import com.example.springmybatisplus.entity.Users;

/**
 * UsersMapper
 */
@Mapper
public interface UsersMapper extends BaseMapper<Users> {
    /**
     * 复杂多表 + 动态 SQL 示例：
     * 统计每个用户（JOIN orders）的订单数、订单总额，
     * 支持按 用户名关键字、最小订单金额 做【可选】筛选。
     *
     * @param nameKeyword 用户名模糊关键字，可空（为空则不筛选）
     * @param minAmount   最小订单金额，可空（为空则不筛选）
     */
    List<UserOrderVO> queryUserOrderStat(
            @Param("nameKeyword") String nameKeyword,
            @Param("minAmount") java.math.BigDecimal minAmount);
}
