package com.example.demo.pojo;

import java.time.LocalDateTime;

import org.hibernate.validator.constraints.URL;

import com.example.demo.anno.State;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Article {
    
    private Integer id;
    @NotEmpty
    @Pattern(regexp = "^.{1,10}$", message = "标题长度必须在1到10个字符之间")
    private String title;
    @NotEmpty
    private String content;
    @URL
    private String coverImg;
    @State(message = "state状态值不合法")
    private String state;
    @NotNull(message = "分类ID不能为空")
    private Integer categoryId;
    private Integer createUser;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}

