package com.dy.yzh.service;

import com.dy.yzh.domain.Loose;

import java.util.List;

public interface LooseService {

    /**
     * 添加单条数据
     */
    void add(Loose loose);

    /**
     * 批量添加
     */
    void addBatch(List<Loose> looses);

    void update(Loose loose);

    /**
     * 根据主键批量更新
     */
    void updateBatch(List<Loose> looses);

    /**
     * 条件查询
     */
    List<Loose> findBy(Loose loose);
    String getLooseUrl(Loose loose);
}

