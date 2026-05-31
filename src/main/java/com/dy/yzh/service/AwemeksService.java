package com.dy.yzh.service;

import com.dy.yzh.domain.Awemeks;

import java.util.List;

public interface AwemeksService {

    /**
     * 添加单条数据
     */
    void add(Awemeks awemeks,String token);
    void delete(Awemeks awemeks);

    /**
     * 批量添加
     */
    void addBatch(List<Awemeks> awemekss);

    void update(Awemeks awemeks);

    /**
     * 根据主键批量更新
     */
    void updateBatch(List<Awemeks> awemekss);

    /**
     * 条件查询
     */
    List<Awemeks> findBy(Awemeks awemeks);
}
