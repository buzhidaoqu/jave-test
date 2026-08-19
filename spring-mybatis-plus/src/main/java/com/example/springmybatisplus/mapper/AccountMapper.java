package com.example.springmybatisplus.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.springmybatisplus.entity.Account;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AccountMapper extends BaseMapper<Account> {
    // 继承 BaseMapper 即可使用 updateById / selectById 等，无需写 XML
}
