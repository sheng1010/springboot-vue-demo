package com.example.demo.pojo.dto;

import lombok.Data;

@Data
public class ArticleQueryDTO {

    private Integer pageNum = 1;

    private Integer pageSize = 10;

    private Integer categoryId;

    private String state;
}
