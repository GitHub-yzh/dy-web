package com.dy.yzh.mapper;

import com.dy.yzh.domain.Commentks;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CommentksMapper {


    void insert(@Param("commentks") Commentks commentks);


    void insertSelective(@Param("commentks") Commentks commentks);


    /**
     * 批量插入
     * <p>提示: 调用时请进行校验，确保list不为空！</p>
     */
    void insertBatch(@Param("commentkss") List<Commentks> commentkss);


    /**
     * 单条更新
     */
    void update(@Param("commentks") Commentks commentks);


    /**
     * 批量更新
     */
    void updateBatch(@Param("commentkss") List<Commentks> commentkss);


    /**
     * 批量合并（数据存在则更新，不存在则插入）
     */
    void mergeBatch(@Param("commentkss") List<Commentks> commentkss);



    /**
     * 条件查询
     */
    List<Commentks> findBy(@Param("commentks") Commentks commentks);
}
