package org.example.todo.repositories;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.example.todo.entity.login.LoginUser;

@Mapper
public interface AuthRepository {

    @Select("SELECT * FROM LOGIN_USER WHERE username = #{username};")
    LoginUser findByUsername(@Param("username") String username);

    @Insert("INSERT INTO LOGIN_USER (username, password, kana_name, role_name) " +
            "VALUES (#{loginUser.username}, #{loginUser.password}, #{loginUser.kanaName}, #{loginUser.roleName})")
    void register(@Param("loginUser") LoginUser loginUser);
}
