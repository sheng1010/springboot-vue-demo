package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.hibernate.validator.constraints.URL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.common.Result;
import com.example.demo.pojo.UserAccount;
import com.example.demo.service.UserAccountService;
import com.example.demo.service.impl.UserServiceImpl;
import com.example.demo.utils.JwtUtil;
import com.example.demo.utils.Md5Util;
import com.example.demo.utils.ThreadLocalUtil;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/userAccount")
@Validated
public class UserAccountController {

    private final ArticleController articleController;

    private final UserServiceImpl userServiceImpl;

    @Autowired
    private UserAccountService userAccountService;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    UserAccountController(UserServiceImpl userServiceImpl, ArticleController articleController) {
        this.userServiceImpl = userServiceImpl;
        this.articleController = articleController;
    }

    @PostMapping("/register")
    public Result register(@Valid @RequestBody UserAccount userAccount) {
            System.out.println("【register请求】username=" + userAccount.getUsername() + ", password=" + userAccount.getPassword());
            String username = userAccount.getUsername();
            String password = userAccount.getPassword();
        //查询用户
        UserAccount u = userAccountService.findByUserName(username);
        if(u == null){
            //没有占用
            //注册
            userAccountService.register(username, password);
            return Result.success();
        }else{
            //占用
            return Result.error("用户名已存在");
        }
        
    }

    @PostMapping("/login")
    public Result login(@Valid @RequestBody UserAccount userAccount) {
        String username = userAccount.getUsername();
        String password = userAccount.getPassword();
        UserAccount u = userAccountService.findByUserName(username);
        if(u != null && u.getPassword().equals(Md5Util.getMD5String(password))){
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", u.getId());
            claims.put("username", u.getUsername());
            String token = JwtUtil.genToken(claims);
            //把token存储到redis中
            stringRedisTemplate.opsForValue().set(token, token, 1, TimeUnit.HOURS);           
            return Result.success(token);
        }else{
            return Result.error("用户名或密码错误");
        }
    }

    @GetMapping("/userAccountInfo")
    public Result<UserAccount> userAccountInfo() {
        //根据用户名查询用户
        Map<Object,String> map = (Map<Object,String>) ThreadLocalUtil.get();
        String username = (String) map.get("username");
        UserAccount u = userAccountService.findByUserName(username);    
        return Result.success(u);
    }

    @PutMapping("/update")
    public Result update(@Valid @RequestBody UserAccount userAccount) {
        userAccountService.update(userAccount);       
        return Result.success();
    }

    @PatchMapping("/updateAvatar")
    public Result updateAvatar(@RequestParam @URL String avatarUrl) {
        userAccountService.updateAvatar(avatarUrl);      
        return Result.success();
    }

    @PatchMapping("/updatePwd")
    public Result updatePwd(@RequestBody Map<String,String> params, @RequestHeader("Authorization")String token) {
        //校验参数
        String oldPassword = params.get("old_pwd");
        String newPassword = params.get("new_pwd");
        String rePassword = params.get("re_pwd");

        if(!StringUtils.hasLength(oldPassword) || !StringUtils.hasLength(newPassword) || !StringUtils.hasLength(rePassword)){
            return Result.error("缺少必要的参数");
        }

        Map<String,Object> map = (Map<String,Object>) ThreadLocalUtil.get();
        String username = (String) map.get("username");
        UserAccount loginuser = userAccountService.findByUserName(username);

        if(!loginuser.getPassword().equals(Md5Util.getMD5String(oldPassword))){
            return Result.error("旧密码错误");
        }
        if(!rePassword.equals(newPassword)){
            return Result.error("两次输入的新密码不一致");
        }
        
        //更新密码
        userAccountService.updatePwd(newPassword);
        //删除redis中的token
        stringRedisTemplate.delete(token);
        return Result.success();
    }
    

}