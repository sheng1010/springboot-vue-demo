package com.example.demo.service;

import com.example.demo.pojo.UserAccount;

public interface UserAccountService {
    //根据用户名查询用户
    UserAccount findByUserName(String username);

    //注册
    void register(String username, String password);
    //更新用户信息
    void update(UserAccount userAccount);
    //更新用户头像
    void updateAvatar(String avatarUrl);
    //更新用户密码
    void updatePwd(String newPassword);

}
