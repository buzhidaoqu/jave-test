package com.example.springmybatisplus.service;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.example.springmybatisplus.entity.Account;
import com.example.springmybatisplus.mapper.AccountMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final AccountMapper accountMapper;

    public AccountService(AccountMapper accountMapper) {
        this.accountMapper = accountMapper;
    }

    /**
     * 转账：从 fromId 扣钱，给 toId 加钱。
     * @Transactional 保证这两步在一个事务里：要么都成功，要么都回滚。
     */
    @Transactional
    public void transfer(Integer fromId, Integer toId, BigDecimal amount) {
        // 1. 扣款
        Account from = accountMapper.selectById(fromId);
        from.setBalance(from.getBalance().subtract(amount));
        accountMapper.updateById(from);

        // 模拟异常（比如余额不足校验、网络错误等）
        if (from.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("余额不足，事务回滚");
        }

        // 2. 入账
        Account to = accountMapper.selectById(toId);
        to.setBalance(to.getBalance().add(amount));
        accountMapper.updateById(to);
    }
}
