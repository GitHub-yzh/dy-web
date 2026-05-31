package com.dy.yzh.controller;


import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Result;
import com.dy.yzh.service.KeyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/awemess")
public class KeyController {

    @Autowired
    KeyService keyService;
    @GetMapping("/KeyAddAwee")
    public Result<String> KeyAddAwee(){
        try{

            String s = keyService.KeyAddAweme();
            return Result.success(s);
        }catch (Exception e){
            return Result.error(400,e.getMessage());
        }
    }
}
