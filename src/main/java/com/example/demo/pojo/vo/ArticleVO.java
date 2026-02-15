package com.example.demo.pojo.vo;

import lombok.Data;

@Data
public class ArticleVO {

    private Integer id;

    private String title;

    private String categoryName;   // ⭐ 分类名称（来自 category 表）

    private String createTime;

    private String state;
}
