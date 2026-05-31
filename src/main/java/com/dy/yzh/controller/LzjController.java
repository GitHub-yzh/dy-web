package com.dy.yzh.controller;


import com.alibaba.fastjson.JSON;
import com.dy.yzh.domain.Comment;
import com.dy.yzh.domain.Commentxhs;
import com.dy.yzh.service.CommentService;
import com.dy.yzh.service.CommentxhsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "/Lzj")
public class LzjController {
    @Autowired
    CommentService commentService;

    @Autowired
    CommentxhsService commentxhsService;


    @GetMapping("/getMsg")
    public String getCommentByUserXhs(String userPhone,String ifText,String delText,String delName, String sole){
        try{
            Commentxhs commentxhs = new Commentxhs();
            commentxhs.setUserId(userPhone);
            if (ifText!=null && !ifText.equals("")){
                String[] array = ifText.split("/");
                List<String> list = new ArrayList<>();
                for (String item : array) {
                    list.add(item);
                }
                commentxhs.setTexts(list);
            }
            if (delText!=null && !delText.equals("")){
                String[] array = delText.split("/");
                List<String> list = new ArrayList<>();
                for (String item : array) {
                    list.add(item);
                }
                commentxhs.setDelText(list);
            }
            if (delName!=null && !delName.equals("")){
                String[] array = delName.split("/");
                List<String> list = new ArrayList<>();
                for (String item : array) {
                    list.add(item);
                }
                commentxhs.setDelName(list);
            }

            if (sole!=null && !sole.equals("")){

                commentxhs.setSole(sole);
            }

            List<Commentxhs> by = commentxhsService.findBy(commentxhs);

            return JSON.toJSONString(by);
        }catch (Exception e){
            return "";
        }


    }
}
