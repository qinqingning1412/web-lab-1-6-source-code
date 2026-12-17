package org.example.web_06;

import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface UserMapper {

    // 登录验证
    @Select("SELECT * FROM users WHERE username = #{username} AND password = #{password}")
    User login(@Param("username") String username, @Param("password") String password);

    // 查询所有普通用户
    @Select("SELECT * FROM users WHERE role = 0")
    List<User> getAllUsers();

    // 根据ID查询
    @Select("SELECT * FROM users WHERE id = #{id}")
    User getById(Integer id);

    // 更新用户
    @Update("UPDATE users SET password=#{password}, name=#{name}, gender=#{gender}, phone=#{phone}, address=#{address}, role=#{role} WHERE id=#{id}")
    int update(User user);

    // 删除用户
    @Delete("DELETE FROM users WHERE id = #{id}")
    int deleteById(Integer id);

    // 注册
    @Insert("INSERT INTO users(username, password, name, gender, phone, address, role) VALUES(#{username}, #{password}, #{name}, #{gender}, #{phone}, #{address}, #{role})")
    int register(User user);
}
