package com.dy.yzh.mapper;

import com.dy.yzh.domain.Loose;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface LooseMapper {


    void insert(@Param("loose") Loose loose);


    void insertSelective(@Param("loose") Loose loose);


    /**
     * 批量插入
     * <p>提示: 调用时请进行校验，确保list不为空！</p>
     */
    void insertBatch(@Param("looses") List<Loose> looses);


    /**
     * 单条更新
     */
    void update(@Param("loose") Loose loose);


    /**
     * 批量更新
     */
    void updateBatch(@Param("looses") List<Loose> looses);


    /**
     * 批量合并（数据存在则更新，不存在则插入）
     */
    void mergeBatch(@Param("looses") List<Loose> looses);



    /**
     * 条件查询
     */
    List<Loose> findBy(@Param("loose") Loose loose);

    /**
     * 条件查询排序
     */
    List<Loose> descfindBy(@Param("loose") Loose loose);
}
