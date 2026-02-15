package com.example.demo.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.pojo.Article;

import com.example.demo.pojo.vo.ArticleVO;

import io.lettuce.core.dynamic.annotation.Param;


@Mapper
public interface ArticleMapper {

    //添加文章
    @Insert("""
    insert into article
    (title, content, cover_img, state, category_id, create_user, create_time, update_time)
    values
    (#{title}, #{content}, #{coverImg}, #{state}, #{categoryId}, #{createUser}, #{createTime}, #{updateTime})
    """)
    void add(Article article);

    // 分页查询文章列表（返回 ArticleVO，包含 categoryName）
    IPage<ArticleVO> listVO(
      Page<ArticleVO> page,
      @Param("userId") Long userId,
      @Param("categoryId") Integer categoryId,
      @Param("state") String state
  );

    //通过id删除文章
    @Delete("delete from article where id = #{id}")
    void delete(Integer id);
}
