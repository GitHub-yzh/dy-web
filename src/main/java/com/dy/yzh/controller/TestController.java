package com.dy.yzh.controller;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.domain.Awemeks;
import com.dy.yzh.domain.Comment;
import com.dy.yzh.service.CommentService;
import com.dy.yzh.utils.DindinMessageUtil;
import com.dy.yzh.utils.HttpClientUtil;
import com.dy.yzh.utils.KsUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/test")
public class TestController {
    @Autowired
    CommentService commentService;

    @GetMapping("/getCommentByUser")
    public String getCommentByUser(String url){
//        String message = DindinMessageUtil.toMessage("评论用户：");
        return "";

    }
    @GetMapping("/ttt")
    public String ttt(){
//
        Map<String,String> jsonObject  = new HashMap<>();
        jsonObject.put("token","e43cdb7cf497e251181c82cb1733951f");
        jsonObject.put("Machine_code","94392e7e3f4078a7ca3c2f127c8ef89e");
        jsonObject.put("timestamp","1756895051907");
        jsonObject.put("banben","1.0");
        jsonObject.put("global_type","web");
        jsonObject.put("secret","8babe931f5f6db9ff5b52a978aac0a3a");
        String s = HttpClientUtil.doFromPost("http://125.208.20.133:88/phone_web_quxiaoxi.php", jsonObject);
        return s;

    }
}
