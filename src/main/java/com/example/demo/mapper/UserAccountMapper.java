package com.example.demo.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.example.demo.pojo.UserAccount;

public interface UserAccountMapper {

    //根据用户名查询用户
    @Select("select * from user_account where username = #{username}")
    UserAccount findByUserName(String username);

    //添加用户
    @Insert("insert into user_account(username, password, create_time, update_time) values(#{username}, #{password}, now(), now())")
    void add(String username, String password);

    @Update("update user_account set nickname = #{nickname}, email = #{email}, user_pic = #{userPic}, update_time = now() where id = #{id}")
    void update(UserAccount userAccount);

    @Update("update user_account set user_pic = #{avatarUrl}, update_time = now() where id = #{id}")
    void updateAvatar(Integer id, String avatarUrl);

    @Update("update user_account set password = #{md5String} where id = #{id}")
    void updatePwd(String md5String, Integer id);

}
