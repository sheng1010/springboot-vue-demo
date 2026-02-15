package com.example.demo.service;

import java.util.List;

import com.example.demo.pojo.Category;

public interface CategoryService {

    //添加分类
    void add(Category category);

    //获取分类列表
    List<Category> list();

    //通过id查找分类
    Category findById(Integer id);

    //更新分类
    void update(Category category);

    //删除分类
    void delete(Integer id);

}
