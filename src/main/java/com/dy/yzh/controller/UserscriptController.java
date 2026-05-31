package com.dy.yzh.controller;


import com.dy.yzh.domain.Userscript;
import com.dy.yzh.service.UserscriptService;
import com.dy.yzh.utils.DindinMessageUtil;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;


/**
 * @author chenzw
 * @date 2025-06-20
 */
@RestController
@RequestMapping(value = "/aaa")
public class UserscriptController {

    @Autowired
    private UserscriptService userscriptService;


    @GetMapping("add")
    public void add(@RequestBody Userscript userscript) {
        userscriptService.add(userscript);
    }

    @GetMapping("update")
    public void update(Userscript userscript) {
        userscriptService.update(userscript);
    }

    @GetMapping("updateadd")
    public void updateAddllq(Userscript userscript) {
        userscriptService.updateAddllq(userscript);
    }


    @GetMapping("select")
    public List<Userscript> findBy(Userscript userscript){
        return userscriptService.findBy(userscript);
    }

    @GetMapping("notice")
    public String notice(Userscript userscript){
        Userscript uss = new Userscript();
        uss.setUserName(userscript.getUserName());
        String webhook = userscriptService.findBy(uss).get(0).getWebhook();
        DindinMessageUtil.toMessage(webhook,"用户："+userscript.getUserName()+"\n关注异常浏览器："+userscript.getLlq1());
        return "";
    }
}

