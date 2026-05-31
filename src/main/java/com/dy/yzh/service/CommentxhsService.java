package com.dy.yzh.service;

import com.dy.yzh.domain.Commentxhs;

import java.util.List;

public interface CommentxhsService {

    /**
     * 添加单条数据
     */
    void add(Commentxhs commentxhs);

    /**
     * 批量添加
     */
    void addBatch(List<Commentxhs> commentxhss);

    void update(Commentxhs commentxhs);

    /**
     * 根据主键批量更新
     */
    void updateBatch(List<Commentxhs> commentxhss);

    /**
     * 条件查询
     */
    List<Commentxhs> findBy(Commentxhs commentxhs);
}

