package com.dy.yzh.service;

import com.dy.yzh.domain.Comment;

import java.util.List;

public interface CommentService {

    /**
     * 添加单条数据
     */
    void add(Comment comment);

    /**
     * 批量添加
     */
    void addBatch(List<Comment> comments);

    void update(Comment comment);

    /**
     * 根据主键批量更新
     */
    void updateBatch(List<Comment> comments);

    /**
     * 条件查询
     */
    List<Comment> findBy(Comment comment);

    /**
     * 获取当天全部新评论
     * @param comment
     * @return
     */
    List<Comment> findByAllThis(Comment comment);


    String sumComment(Comment comment);
}

