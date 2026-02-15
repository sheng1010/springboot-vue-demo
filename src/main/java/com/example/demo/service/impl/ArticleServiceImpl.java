package com.example.demo.service.impl;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.demo.mapper.ArticleMapper;
import com.example.demo.pojo.Article;
import com.example.demo.pojo.Pagebean;
import com.example.demo.pojo.dto.ArticleQueryDTO;
import com.example.demo.pojo.vo.ArticleVO;
import com.example.demo.service.ArticleService;
import com.example.demo.utils.ThreadLocalUtil;


@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    @Override
    public void add(Article article) {
        article.setCreateTime(LocalDateTime.now());
        article.setUpdateTime(LocalDateTime.now());
        Map<String,Object> map = (Map<String,Object>) ThreadLocalUtil.get();
        Integer userId = (Integer) map.get("id");
        article.setCreateUser(userId);
        articleMapper.add(article);
    }

@Override
public Pagebean<ArticleVO> list(ArticleQueryDTO dto) {
    Map<String, Object> map = (Map<String, Object>) ThreadLocalUtil.get();
    if (map == null) throw new RuntimeException("未登录");

    Long userId = Long.valueOf(map.get("id").toString());

    Page<ArticleVO> page = new Page<>(dto.getPageNum(), dto.getPageSize());

    IPage<ArticleVO> result = articleMapper.listVO(page, userId, dto.getCategoryId(), dto.getState());

    Pagebean<ArticleVO> pb = new Pagebean<>();
    pb.setTotal(result.getTotal());
    pb.setItems(result.getRecords());
    return pb;
}

@Override
public void delete(Integer id) {
    articleMapper.delete(id);
}
    
}
