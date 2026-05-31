package com.dy.yzh.mapper;

import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Comment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author chenzw
 * @date 2024-01-06
 */
@Mapper
public interface CommentMapper {


    void insert(@Param("comment") Comment comment);


    void insertSelective(@Param("comment") Comment comment);


    /**
     * 批量插入
     * <p>提示: 调用时请进行校验，确保list不为空！</p>
     */
    void insertBatch(@Param("comments") List<Comment> comments);


    /**
     * 单条更新
     */
    void update(@Param("comment") Comment comment);


    /**
     * 批量更新
     */
    void updateBatch(@Param("comments") List<Comment> comments);


    /**
     * 批量合并（数据存在则更新，不存在则插入）
     */
    void mergeBatch(@Param("comments") List<Comment> comments);



    /**
     * 条件查询
     */
    List<Comment> findBy(@Param("comment") Comment comment);

    List<Comment> findByAllThis(@Param("comment") Comment comment);

    String sumComment(@Param("comment") Comment comment);
}

