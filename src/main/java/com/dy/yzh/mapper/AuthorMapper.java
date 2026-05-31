package com.dy.yzh.mapper;

import com.dy.yzh.domain.Author;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AuthorMapper {


    void insert(@Param("author") Author author);


    void insertSelective(@Param("author") Author author);




    /**
     * 单条更新
     */
    void update(@Param("author") Author author);
    void delete(@Param("author") Author author);



    /**
     * 条件查询
     */
    List<Author> findBy(@Param("author") Author author);
}

