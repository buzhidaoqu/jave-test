package com.example.springmybatisplus.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.springmybatisplus.common.PagesResult;
import com.example.springmybatisplus.entity.Users;
import com.example.springmybatisplus.convert.UsersConverter;
import com.example.springmybatisplus.mapper.UsersMapper;
import com.example.springmybatisplus.dto.UsersSaveDTO;
import com.example.springmybatisplus.vo.UsersVO;

@Service
public class UsersBizServiceImpl extends ServiceImpl<UsersMapper, Users> implements UsersBizService {

    // 老账户未设置密码时的默认密码（仅学习/演示用，生产务必由用户注册时设置并用 BCrypt 加密）
    private static final String DEFAULT_PWD = "123456";

    @Override
    public UsersVO addUser(UsersSaveDTO users) {
        Users user = new Users();
        user.setName(users.getName());
        user.setAge(users.getAge());
        user.setEmail(users.getEmail());
        user.setPhone(users.getPhone());
        // 密码留空则用默认密码（仅演示用；生产应由注册流程设置并 BCrypt 加密）
        user.setPassword(users.getPassword() == null || users.getPassword().isBlank()
                ? DEFAULT_PWD
                : users.getPassword());
        // 用户名校验交给 @Valid（在 DTO 字段上声明），这里保留后端兜底的业务规则
        if (user.getName() == null || user.getName().isBlank()) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        if (user.getStatus() == null) {
            user.setStatus("ACTIVE"); // 状态由后端定，前端不能传
        }
        // save 是 IService 提供的，底层调 baseMapper.insert
        save(user);

        // MapStruct 自动把 Users → UsersVO，字段同步（加了 email 也不会漏）
        return UsersConverter.INSTANCE.toVO(user);
    }

    @Override
    public PagesResult<UsersVO> pageUsers(long current, long size) {
        IPage<Users> page = page(new Page<>(current, size), new LambdaQueryWrapper<>());

        // 一行搞定 List<Users> → List<UsersVO>，不用手写 stream().map()
        List<UsersVO> voList = UsersConverter.INSTANCE.toVOList(page.getRecords());

        PagesResult<UsersVO> result = new PagesResult<>();
        result.setCurrent(page.getCurrent());
        result.setSize(page.getSize());
        result.setTotal(page.getTotal());
        result.setPages(page.getPages());
        result.setRecords(voList);
        return result;
    }

    @Override
    public Users checkLogin(String phone, String password) {
        // 按手机号查
        Users user = this.lambdaQuery().eq(Users::getPhone, phone).one();
        if (user == null) {
            return null;
        }
        // 兼容老账户：若库里 password 为空（历史未初始化），按默认密码兜底
        String realPwd = user.getPassword();
        if (realPwd == null || realPwd.isBlank()) {
            realPwd = DEFAULT_PWD;
        }
        // ⚠️ 学习阶段简化：明文比对。生产必须用 BCryptPasswordEncoder.matches(password, realPwd)
        if (!password.equals(realPwd)) {
            return null;
        }
        return user;
    }

}
