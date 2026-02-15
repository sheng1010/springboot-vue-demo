package com.example.demo.service;

import com.example.demo.pojo.Article;
import com.example.demo.pojo.Pagebean;
import com.example.demo.pojo.dto.ArticleQueryDTO;
import com.example.demo.pojo.vo.ArticleVO;

public interface ArticleService {

    //添加文章
    void add(Article article);

    //分页查询文章列表
    Pagebean<ArticleVO> list(ArticleQueryDTO dto);

    //删除文章
    void delete(Integer id);

}
