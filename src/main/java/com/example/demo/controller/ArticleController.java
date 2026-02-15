package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.common.Result;
import com.example.demo.pojo.Article;
import com.example.demo.pojo.Pagebean;
import com.example.demo.pojo.dto.ArticleQueryDTO;
import com.example.demo.pojo.vo.ArticleVO;
import com.example.demo.service.ArticleService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;





@RestController
@RequestMapping("/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;
    

    @PostMapping
    public Result add(@RequestBody @Validated Article article) {        
        articleService.add(article);
        return Result.success("文章发布成功");
    }

    @GetMapping("/list")
    public Result<Pagebean<ArticleVO>> list(ArticleQueryDTO dto) {
    Pagebean<ArticleVO> pb = articleService.list(dto);
    return Result.success(pb);
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        articleService.delete(id);
        return Result.success("文章删除成功");
    }

}

