package com.example.springmybatisplus;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.springmybatisplus.entity.User;
import com.example.springmybatisplus.entity.UserOrderVO;
import com.example.springmybatisplus.mapper.UserMapper;
import com.example.springmybatisplus.mapper.UserOrderMapper;
import com.example.springmybatisplus.mapper.AccountMapper;
import com.example.springmybatisplus.service.AccountService;
import com.example.springmybatisplus.service.AopDemoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DemoRunner implements CommandLineRunner {

    // 直接注入继承自 BaseMapper 的 UserMapper，无需手动 getMapper
    private final UserMapper userMapper;
    private final UserOrderMapper userOrderMapper;
    private final AccountService accountService;
    private final AccountMapper accountMapper;
    private final AopDemoService aopDemoService;

    // 构造器注入（Spring 推荐写法，等价 @Autowired）
    public DemoRunner(UserMapper userMapper, UserOrderMapper userOrderMapper,
                      AccountService accountService, AccountMapper accountMapper,
                      AopDemoService aopDemoService) {
        this.userMapper = userMapper;
        this.userOrderMapper = userOrderMapper;
        this.accountService = accountService;
        this.accountMapper = accountMapper;
        this.aopDemoService = aopDemoService;
    }

    @Override
    public void run(String... args) {
        System.out.println("\n========== 一、新增 insert（自增 id 自动回填） ==========");
        User u = new User();
        u.setName("赵六");
        u.setAge(22);
        u.setEmail("zhaoliu@test.com");
        u.setStatus("1");
        userMapper.insert(u);
        System.out.println("插入后 id 回填 = " + u.getId());

        System.out.println("\n========== 二、查询 selectById / selectList ==========");
        User one = userMapper.selectById(u.getId());
        System.out.println("selectById: " + one);
        System.out.println("selectList(null) 全部条数 = " + userMapper.selectList(null).size());

        System.out.println("\n========== 三、修改 updateById ==========");
        u.setAge(23);
        userMapper.updateById(u);
        System.out.println("updateById 后: " + userMapper.selectById(u.getId()));

        System.out.println("\n========== 四、条件构造器 QueryWrapper（Java 拼 WHERE） ==========");
        QueryWrapper<User> qw = new QueryWrapper<>();
        qw.gt("age", 18)               // age > 18
          .like("name", "赵")          // name LIKE '%赵%'
          .orderByDesc("age");         // ORDER BY age DESC
        System.out.println("QueryWrapper 结果: " + userMapper.selectList(qw));

        System.out.println("\n========== 五、LambdaQueryWrapper（方法引用，防列名写错） ==========");
        LambdaQueryWrapper<User> lw = new LambdaQueryWrapper<>();
        lw.gt(User::getAge, 18).like(User::getName, "赵");
        System.out.println("LambdaQueryWrapper 结果: " + userMapper.selectList(lw));

        System.out.println("\n========== 六、分页插件 selectPage ==========");
        Page<User> page = new Page<>(1, 10);   // 第 1 页，每页 10 条
        IPage<User> result = userMapper.selectPage(page, null);
        System.out.println("当前页数据条数 = " + result.getRecords().size());
        System.out.println("总条数 = " + result.getTotal());
        System.out.println("总页数 = " + result.getPages());

        System.out.println("\n========== 七、删除 deleteById ==========");
        userMapper.deleteById(u.getId());
        System.out.println("删除后 selectById: " + userMapper.selectById(u.getId()));

        System.out.println("\n========== 八、复杂多表 + 动态 SQL（MP 里仍用原生 XML） ==========");
        // 场景：统计每个用户的订单数、订单总额；支持按用户名、最小金额可选筛选
        System.out.println("-- 无条件：所有用户统计 --");
        List<UserOrderVO> all = userOrderMapper.queryUserOrderStat(null, null);
        all.forEach(System.out::println);

        System.out.println("-- 动态条件1：用户名包含「张」 --");
        userOrderMapper.queryUserOrderStat("张", null).forEach(System.out::println);

        System.out.println("-- 动态条件2：订单金额 >= 100 --");
        userOrderMapper.queryUserOrderStat(null, new BigDecimal("100")).forEach(System.out::println);

        System.out.println("\n========== 九、事务 @Transactional 演示（account 表） ==========");
        System.out.println("初始: " + accountMapper.selectList(null));

        // 场景A：正常转账 100（张三800 -> 700，李四1200 -> 1300），事务提交
        try {
            accountService.transfer(1, 2, new BigDecimal("100"));
            System.out.println("A. 转账100成功，已提交: " + accountMapper.selectList(null));
        } catch (Exception e) {
            System.out.println("A. 异常: " + e.getMessage());
        }

        // 场景B：转账 9999 触发余额不足异常，事务回滚（张三应保持 700，不被扣成负数）
        try {
            accountService.transfer(1, 2, new BigDecimal("9999"));
            System.out.println("B. 不应到这里");
        } catch (Exception e) {
            System.out.println("B. 捕获异常(预期): " + e.getMessage());
            System.out.println("B. 回滚后数据(张三仍是700，没被扣): " + accountMapper.selectList(null));
        }

        System.out.println("\n========== 十、AOP 切面演示（LogAspect 自动生效） ==========");
        aopDemoService.doWork("打印日志任务");
        int sum = aopDemoService.add(3, 5);
        System.out.println("AopDemoService.add(3,5) = " + sum + "（注意上面两次调用都被切面打印了 Before/After）");

        System.out.println("\n========== 演示完毕 ==========\n");
    }
}
