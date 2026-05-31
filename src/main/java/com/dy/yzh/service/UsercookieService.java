package com.dy.yzh.service;

import com.dy.yzh.domain.Usercookie;

import java.util.List;

public interface UsercookieService {

    /**
     * 添加单条数据
     */
    void add(Usercookie usercookie);

    /**
     * 批量添加
     */
    void addBatch(List<Usercookie> usercookies);

    void update(Usercookie usercookie);

    /**
     * 根据主键批量更新
     */
    void updateBatch(List<Usercookie> usercookies);

    /**
     * 条件查询
     */
    List<Usercookie> findBy(Usercookie usercookie);
}
