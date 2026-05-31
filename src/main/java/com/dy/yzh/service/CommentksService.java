package com.dy.yzh.service;

import com.dy.yzh.domain.Commentks;

import java.util.List;

public interface CommentksService {

    /**
     * 添加单条数据
     */
    void add(Commentks commentks);

    /**
     * 批量添加
     */
    void addBatch(List<Commentks> commentkss);

    void update(Commentks commentks);

    /**
     * 根据主键批量更新
     */
    void updateBatch(List<Commentks> commentkss);

    /**
     * 条件查询
     */
    List<Commentks> findBy(Commentks commentks);
}

