package com.example.springmybatisplus.vo;

/**
 * 出参 VO（View Object）：接口返回给前端的数据结构。
 * 只含前端要展示的字段，脱敏（不含 email / status 等内部/敏感字段）。
 */
public class UserVO {
    private Integer id;
    private String name;
    private Integer age;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
