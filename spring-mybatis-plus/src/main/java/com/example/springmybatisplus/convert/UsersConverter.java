package com.example.springmybatisplus.convert;

import java.util.List;

import org.mapstruct.Mapper;

import com.example.springmybatisplus.entity.Users;
import com.example.springmybatisplus.vo.UsersVO;

/**
 * MapStruct 转换器：编译期自动生成 Users → UsersVO 的映射代码。
 * 这里用 INSTANCE 静态实例模式（不走 Spring 注入），所以不需要 componentModel = "spring"。
 *
 * 同名字段（id/name/age/email）MapStruct 自动映射；
 * 若 VO 字段名和 Entity 不同（如 userName ↔ name），用 @Mapping(source="name", target="userName") 声明即可，漏声明编译就报错。
 * 多个字段要映射时，直接并列写多个 @Mapping 即可（新写法支持）。
 */
@Mapper
public interface UsersConverter {
    UsersConverter INSTANCE = org.mapstruct.factory.Mappers.getMapper(UsersConverter.class);

    UsersVO toVO(Users users);

    List<UsersVO> toVOList(List<Users> users);
}
