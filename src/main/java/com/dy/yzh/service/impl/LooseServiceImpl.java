package com.dy.yzh.service.impl;

import com.dy.yzh.domain.Loose;
import com.dy.yzh.mapper.LooseMapper;
import com.dy.yzh.service.LooseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class LooseServiceImpl implements LooseService {

    @Autowired
    private LooseMapper looseMapper;

    Map<String,Integer> looseSun = new HashMap<>();


    /**
     * 单条添加
     */
    @Override
    public void add(Loose loose) {
        looseMapper.insert(loose);
    }

    /**
     * 批量添加
     */
    @Override
    public void addBatch(List<Loose> looses) {
        if (looses.isEmpty()) {
            return;
        }
        looseMapper.insertBatch(looses);
    }

    /**
     * 单条更新
     */
    @Override
    public void update(Loose loose) {
        looseMapper.update(loose);
    }

    /**
     * 批量更新
     */
    @Override
    public void updateBatch(List<Loose> looses) {
        if (looses.isEmpty()) {
            return;
        }
        looseMapper.updateBatch(looses);
    }

    /**
     * 条件查询
     */
    @Override
    public List<Loose> findBy(Loose loose) {


        return looseMapper.findBy(loose);
    }

    @Override
    public String getLooseUrl(Loose loose) {
        String looseurl = "";
        List<Loose> by = looseMapper.descfindBy(loose);
        if (by.size()>0) {
            String name = loose.getName();
            Integer i = looseSun.get(name);
            if (i == null) {
                looseurl = by.get(0).getUrl();
                looseSun.put(name, 1);
            } else {
                if (i < by.size()) {
                    looseurl = by.get(i).getUrl();
                    looseSun.put(name, i+1);
                } else {
                    looseurl = by.get(0).getUrl();
                    looseSun.put(name, 1);
                }
            }
        }
        return looseurl;
    }
}
