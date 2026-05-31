package com.dy.yzh.mapper;

import com.dy.yzh.domain.Commentxhs;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CommentxhsMapper {


    void insert(@Param("commentxhs") Commentxhs commentxhs);


    void insertSelective(@Param("commentxhs") Commentxhs commentxhs);


    /**
     * 批量插入
     * <p>提示: 调用时请进行校验，确保list不为空！</p>
     */
    void insertBatch(@Param("commentxhss") List<Commentxhs> commentxhss);


    /**
     * 单条更新
     */
    void update(@Param("commentxhs") Commentxhs commentxhs);


    /**
     * 批量更新
     */
    void updateBatch(@Param("commentxhss") List<Commentxhs> commentxhss);


    /**
     * 批量合并（数据存在则更新，不存在则插入）
     */
    void mergeBatch(@Param("commentxhss") List<Commentxhs> commentxhss);



    /**
     * 条件查询
     */
    List<Commentxhs> findBy(@Param("commentxhs") Commentxhs commentxhs);
}
