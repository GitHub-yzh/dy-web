package com.dy.yzh.service.impl;

import com.dy.yzh.domain.Usercookie;
import com.dy.yzh.mapper.UsercookieMapper;
import com.dy.yzh.service.UsercookieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsercookieServiceImpl implements UsercookieService {

    @Autowired
    private UsercookieMapper usercookieMapper;


    /**
     * 单条添加
     */
    @Override
    public void add(Usercookie usercookie) {
        usercookieMapper.insert(usercookie);
    }

    /**
     * 批量添加
     */
    @Override
    public void addBatch(List<Usercookie> usercookies) {
        if (usercookies.isEmpty()) {
            return;
        }
        usercookieMapper.insertBatch(usercookies);
    }

    /**
     * 单条更新
     */
    @Override
    public void update(Usercookie usercookie) {
        usercookieMapper.update(usercookie);
    }

    /**
     * 批量更新
     */
    @Override
    public void updateBatch(List<Usercookie> usercookies) {
        if (usercookies.isEmpty()) {
            return;
        }
        usercookieMapper.updateBatch(usercookies);
    }

    /**
     * 条件查询
     */
    @Override
    public List<Usercookie> findBy(Usercookie usercookie) {
        return usercookieMapper.findBy(usercookie);
    }
}
