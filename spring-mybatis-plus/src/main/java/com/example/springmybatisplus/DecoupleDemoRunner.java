package com.example.springmybatisplus;

import com.example.springmybatisplus.service.OrderService;
import com.example.springmybatisplus.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

/**
 * 演示"依赖接口而非实现（解耦）"。
 *
 * 运行本项目（SpringMybatisPlusApplication）后，这个 Runner 会自动执行，
 * 你可以从控制台看到：业务代码只认 UserService 接口，背后换实现零改动。
 */
@Component
public class DecoupleDemoRunner implements CommandLineRunner {

    private final ApplicationContext ctx;
    private final OrderService orderService;

    // 构造器注入：按类型找 UserService 的"调用方" OrderService
    @Autowired
    public DecoupleDemoRunner(ApplicationContext ctx, OrderService orderService) {
        this.ctx = ctx;
        this.orderService = orderService;
    }

    @Override
    public void run(String... args) {
        System.out.println("===== 解耦示例开始 =====");

        // 1) 从容器直接取 Bean（按类型）：等效于 @Autowired private UserService x
        UserService api = ctx.getBean(UserService.class);
        System.out.println("容器里按 UserService.class 取到的默认实现：");
        System.out.println("  -> " + api.getById(1L));

        // 2) 业务方 OrderService 内部只认接口，调用时不知道背后是谁
        System.out.println("业务方 OrderService 调接口：");
        orderService.showUser(2L);

        System.out.println("===== 解耦示例结束 =====");
        System.out.println("提示：想换实现，只需在 Db/Api 实现类上加 @Primary，");
        System.out.println("      或把 OrderService 的 @Qualifier 名字改掉，业务代码一行不动。");
    }
}
