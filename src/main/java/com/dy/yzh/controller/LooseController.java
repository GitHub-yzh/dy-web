package com.dy.yzh.controller;

import com.dy.yzh.domain.Author;
import com.dy.yzh.domain.Loose;
import com.dy.yzh.domain.Result;
import com.dy.yzh.service.AuthorService;
import com.dy.yzh.service.LooseService;
import com.dy.yzh.utils.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/loose")
public class LooseController {

    @Autowired
    private LooseService looseService;


    @GetMapping("/getLooseUrl")
    public Result<String> getLooseUrl(String name) {
        try{
            Loose loose = new Loose();
            loose.setName(name);
            String looseUrl = looseService.getLooseUrl(loose);

            return  Result.success(looseUrl);
        }catch (Exception e){
            return Result.error(400,e.getMessage());
        }

    }
}