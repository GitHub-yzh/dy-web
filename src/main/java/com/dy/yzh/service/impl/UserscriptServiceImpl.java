package com.dy.yzh.service.impl;


import com.dy.yzh.domain.Userscript;
import com.dy.yzh.mapper.UserscriptMapper;
import com.dy.yzh.service.UserscriptService;
import com.dy.yzh.utils.DindinMessageUtil;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * @author chenzw
 * @date 2025-06-20
 */
@Service
public class UserscriptServiceImpl implements UserscriptService {

    @Autowired
    private UserscriptMapper userscriptMapper;


    /**
     * 单条添加
     */
    @Override
    public void add(Userscript userscript) {
        userscriptMapper.insert(userscript);
    }

    /**
     * 批量添加
     */
    @Override
    public void addBatch(List<Userscript> userscripts) {
        if (userscripts.isEmpty()) {
            return;
        }
        userscriptMapper.insertBatch(userscripts);
    }

    /**
     * 单条更新
     */
    @Override
    public void update(Userscript userscript) {
        userscriptMapper.update(userscript);
    }

    @Override
    public void updateAddllq(Userscript userscript) {
        Userscript uuu = new Userscript();
        uuu.setUserName(userscript.getUserName());
        int llqsun = 0;
        if(userscript.getLlq1()!= null){
            Integer llq1 = Integer.valueOf(userscriptMapper.findBy(uuu).get(0).getLlq1());
            llqsun = llq1+1;
            if (llqsun>=100) {
                String webhook = userscriptMapper.findBy(uuu).get(0).getWebhook();
                DindinMessageUtil.toMessage(webhook,"用户："+userscript.getUserName()+"\nEdge当日关注数量超100："+llqsun);
            }
            userscript.setLlq1(String.valueOf(llq1+1));
        }else if(userscript.getLlq2()!= null){
            Integer llq1 = Integer.valueOf(userscriptMapper.findBy(uuu).get(0).getLlq2());
            userscript.setLlq2(String.valueOf(llq1+1));
            llqsun = llq1+1;
            if (llqsun>=100) {
                String webhook = userscriptMapper.findBy(uuu).get(0).getWebhook();
                DindinMessageUtil.toMessage(webhook,"用户："+userscript.getUserName()+"\nVia当日关注数量超100："+llqsun);
            }
        }else if(userscript.getLlq3()!= null){
            Integer llq1 = Integer.valueOf(userscriptMapper.findBy(uuu).get(0).getLlq3());
            userscript.setLlq3(String.valueOf(llq1+1));
            llqsun = llq1+1;
            if (llqsun>=100) {
                String webhook = userscriptMapper.findBy(uuu).get(0).getWebhook();
                DindinMessageUtil.toMessage(webhook,"用户："+userscript.getUserName()+"\n搜狗浏览器极速版当日关注数量超100："+llqsun);
            }
        }else if(userscript.getLlq4()!= null){
            Integer llq1 = Integer.valueOf(userscriptMapper.findBy(uuu).get(0).getLlq4());
            userscript.setLlq4(String.valueOf(llq1+1));
            llqsun = llq1+1;
            if (llqsun>=100) {
                String webhook = userscriptMapper.findBy(uuu).get(0).getWebhook();
                DindinMessageUtil.toMessage(webhook,"用户："+userscript.getUserName()+"\nQQ浏览器当日关注数量超100："+llqsun);
            }
        }else if(userscript.getLlq5()!= null){
            Integer llq1 = Integer.valueOf(userscriptMapper.findBy(uuu).get(0).getLlq5());
            userscript.setLlq5(String.valueOf(llq1+1));
            llqsun = llq1+1;
            if (llqsun>=100) {
                String webhook = userscriptMapper.findBy(uuu).get(0).getWebhook();
                DindinMessageUtil.toMessage(webhook,"用户："+userscript.getUserName()+"\nalook浏览器当日关注数量超100："+llqsun);
            }
        }else if(userscript.getLlq6()!= null){
            Integer llq1 = Integer.valueOf(userscriptMapper.findBy(uuu).get(0).getLlq6());
            userscript.setLlq6(String.valueOf(llq1+1));
            llqsun = llq1+1;
            if (llqsun>=100) {
                String webhook = userscriptMapper.findBy(uuu).get(0).getWebhook();
                DindinMessageUtil.toMessage(webhook,"用户："+userscript.getUserName()+"\nx浏览器当日关注数量超100："+llqsun);
            }
        }else if(userscript.getLlq7()!= null){
            Integer llq1 = Integer.valueOf(userscriptMapper.findBy(uuu).get(0).getLlq7());
            userscript.setLlq7(String.valueOf(llq1+1));
            llqsun = llq1+1;
            if (llqsun>=100) {
                String webhook = userscriptMapper.findBy(uuu).get(0).getWebhook();
                DindinMessageUtil.toMessage(webhook,"用户："+userscript.getUserName()+"\n迅雷浏览器当日关注数量超100："+llqsun);
            }
        }else if(userscript.getLlq8()!= null){
            Integer llq1 = Integer.valueOf(userscriptMapper.findBy(uuu).get(0).getLlq8());
            userscript.setLlq8(String.valueOf(llq1+1));
            llqsun = llq1+1;
            if (llqsun>=100) {
                String webhook = userscriptMapper.findBy(uuu).get(0).getWebhook();
                DindinMessageUtil.toMessage(webhook,"用户："+userscript.getUserName()+"\n360极速浏览器当日关注数量超100："+llqsun);
            }
        }else if(userscript.getLlq9()!= null){
            Integer llq1 = Integer.valueOf(userscriptMapper.findBy(uuu).get(0).getLlq9());
            userscript.setLlq9(String.valueOf(llq1+1));
            llqsun = llq1+1;
            if (llqsun>=100) {
                String webhook = userscriptMapper.findBy(uuu).get(0).getWebhook();
                DindinMessageUtil.toMessage(webhook,"用户："+userscript.getUserName()+"\n傲游浏览器当日关注数量超100："+llqsun);
            }
        }else if(userscript.getLlq10()!= null){
            Integer llq1 = Integer.valueOf(userscriptMapper.findBy(uuu).get(0).getLlq10());
            userscript.setLlq10(String.valueOf(llq1+1));
            llqsun = llq1+1;
            if (llqsun>=100) {
                String webhook = userscriptMapper.findBy(uuu).get(0).getWebhook();
                DindinMessageUtil.toMessage(webhook,"用户："+userscript.getUserName()+"\nChrome当日关注数量超100："+llqsun);
            }
        }


        userscriptMapper.update(userscript);
    }

    /**
     * 批量更新
     */
    @Override
    public void updateBatch(List<Userscript> userscripts) {
        if (userscripts.isEmpty()) {
            return;
        }
        userscriptMapper.updateBatch(userscripts);
    }

    /**
     * 条件查询
     */
    @Override
    public List<Userscript> findBy(Userscript userscript) {
        return userscriptMapper.findBy(userscript);
    }
}

