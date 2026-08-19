package com.example.springmybatisplus.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springmybatisplus.entity.UserOrderVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
// 继承 BaseMapper<UserOrderVO> 是为了"免配置"拿到一个可被 Spring 管理的 Mapper Bean。
// 但注意：BaseMapper 的泛型只是约定，本例我们不用它的内置方法，只写自己的多表方法。
public interface UserOrderMapper extends BaseMapper<UserOrderVO> {

    /**
     * 复杂多表 + 动态 SQL 示例：
     * 统计每个用户（JOIN orders）的订单数、订单总额，
     * 支持按 用户名关键字、最小订单金额 做【可选】筛选。
     *
     * @param nameKeyword  用户名模糊关键字，可空（为空则不筛选）
     * @param minAmount    最小订单金额，可空（为空则不筛选）
     */
    List<UserOrderVO> queryUserOrderStat(
            @Param("nameKeyword") String nameKeyword,
            @Param("minAmount") java.math.BigDecimal minAmount);
}
