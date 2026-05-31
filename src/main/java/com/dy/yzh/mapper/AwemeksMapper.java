package com.dy.yzh.mapper;

import com.dy.yzh.domain.Awemeks;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AwemeksMapper {


    void insert(@Param("awemeks") Awemeks awemeks);

    void delete(@Param("awemeks") Awemeks awemeks);


    void insertSelective(@Param("awemeks") Awemeks awemeks);


    /**
     * 批量插入
     * <p>提示: 调用时请进行校验，确保list不为空！</p>
     */
    void insertBatch(@Param("awemekss") List<Awemeks> awemekss);


    /**
     * 单条更新
     */
    void update(@Param("awemeks") Awemeks awemeks);


    /**
     * 批量更新
     */
    void updateBatch(@Param("awemekss") List<Awemeks> awemekss);


    /**
     * 批量合并（数据存在则更新，不存在则插入）
     */
    void mergeBatch(@Param("awemekss") List<Awemeks> awemekss);



    /**
     * 条件查询
     */
    List<Awemeks> findBy(@Param("awemeks") Awemeks awemeks);
}
