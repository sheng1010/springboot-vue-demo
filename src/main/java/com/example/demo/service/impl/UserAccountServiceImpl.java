package com.example.demo.service.impl;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.mapper.UserAccountMapper;
import com.example.demo.pojo.UserAccount;
import com.example.demo.service.UserAccountService;
import com.example.demo.utils.Md5Util;
import com.example.demo.utils.ThreadLocalUtil;

@Service
public class UserAccountServiceImpl implements UserAccountService {

    @Autowired
    private UserAccountMapper userAccountMapper;

    @Override
    public UserAccount findByUserName(String username) {
        UserAccount u = userAccountMapper.findByUserName(username);
        return u;
    }

    @Override
    public void register(String username, String password) {
        //加密
        String md5String = Md5Util.getMD5String(password);
        //添加
        userAccountMapper.add(username, md5String);
    }

    @Override
    public void update(UserAccount userAccount) {
        userAccountMapper.update(userAccount);
    }

    @Override
    public void updateAvatar(String avatarUrl) {
        Map<String,Object> map = (Map<String,Object>) ThreadLocalUtil.get();
        Integer id = (Integer) map.get("id");
        userAccountMapper.updateAvatar(id, avatarUrl);
    }

    @Override
    public void updatePwd(String newPassword) {
        Map<String,Object> map = (Map<String,Object>) ThreadLocalUtil.get();
        Integer id = (Integer) map.get("id");
        userAccountMapper.updatePwd(Md5Util.getMD5String(newPassword), id);
    }

}
