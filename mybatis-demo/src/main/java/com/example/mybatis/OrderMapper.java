package com.example.mybatis;

public interface OrderMapper {
    /**
     * 关联查询：查出订单，并把它对应的用户一起查出来（一对一）。
     * 结果通过 OrderMapper.xml 里的 resultMap="orderMap" 映射到 Order 对象。
     */
    Order findOrderWithUser(Integer id);
}
