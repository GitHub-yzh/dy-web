package com.dy.yzh.service;


import com.dy.yzh.domain.Userscript;

import java.util.List;

/**
 * @author chenzw
 * @date 2025-06-20
 */
public interface UserscriptService {

    /**
     * 添加单条数据
     */
    void add(Userscript userscript);

    /**
     * 批量添加
     */
    void addBatch(List<Userscript> userscripts);

    void update(Userscript userscript);
    void updateAddllq(Userscript userscript);

    /**
     * 根据主键批量更新
     */
    void updateBatch(List<Userscript> userscripts);

    /**
     * 条件查询
     */
    List<Userscript> findBy(Userscript userscript);
}

