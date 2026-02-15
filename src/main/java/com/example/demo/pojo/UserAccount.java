package com.example.demo.pojo;

import java.time.LocalDateTime;

import com.example.demo.validation.LoginGroup;
import com.example.demo.validation.UpdateGroup;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserAccount {

    @NotNull(message = "ID不能为空", groups = UpdateGroup.class)
    private Long id;
    @NotBlank(message = "用户名不能为空", groups = {LoginGroup.class, UpdateGroup.class})
    @Pattern(
        regexp = "^\\S{2,16}$",
        message = "用户名长度必须是 2-16 位，且不能包含空格"
    )
    private String username;
    @NotBlank(message = "密码不能为空", groups = LoginGroup.class)
    @Pattern(
        regexp = "^\\S{5,16}$",
        message = "密码长度必须是 5-16 位，且不能包含空格"
    )
    private String password;
    @NotEmpty(message = "昵称不能为空", groups = UpdateGroup.class)
    @Pattern(
        regexp = "^\\S{1,10}$",
        message = "昵称长度必须是 1-10 位，且不能包含空格"
    )
    private String nickname;
    @NotEmpty(message = "邮箱不能为空", groups = UpdateGroup.class)
    @Email(message = "邮箱格式不正确")
    private String email;
    private String userPic;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}
