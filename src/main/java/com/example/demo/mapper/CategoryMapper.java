package com.example.demo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import com.example.demo.pojo.Category;

@Mapper
public interface CategoryMapper {

    //添加分类
    @Insert("insert into category(category_name, category_alias, create_user, create_time, update_time) values(#{categoryName}, #{categoryAlias}, #{createUser}, now(), now())")
    void add(Category category);

    //获取分类列表
    @Select("select * from category where create_user = #{userId}")
    List<Category> list(Integer userId);

    //通过id查找分类
    @Select("select * from category where id = #{id}")
    Category findById(Integer id);

    //更新分类
    @Update("update category set category_name = #{categoryName}, category_alias = #{categoryAlias}, update_time = #{updateTime} where id = #{id}")
    void update(Category category);

    //通过id删除分类
    @Delete("delete from category where id = #{id}")
    void delete(Integer id);

}
