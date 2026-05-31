package com.dy.yzh.controller;


import com.alibaba.fastjson.JSON;
import com.dy.yzh.Schedule.ScheduleTask;
import com.dy.yzh.domain.Comment;
import com.dy.yzh.domain.Commentxhs;
import com.dy.yzh.service.CommentService;
import com.dy.yzh.service.CommentxhsService;
import com.dy.yzh.utils.Email_Code;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/auto")
public class CommentController {
    @Autowired
    CommentService commentService;

    @Autowired
    CommentxhsService commentxhsService;

    public static Map<String,Integer> usergetCommentMap = new HashMap<>();

    @GetMapping("/getCommentByUser")
    public String getCommentByUser(String userPhone,String ifText,String delText,String delName, String sole,String gender){
        try{
//            Integer i = usergetCommentMap.get(userPhone);
//            if (i==null){
//                try{
//                    Email_Code.sendMsg("1320136421@qq.com","账号开始运行："+userPhone, "运行:"+userPhone);
//
//                }catch (Exception e){
//                }
//
//            }
            usergetCommentMap.put(userPhone,1);
            Comment comment = new Comment();
            comment.setUserId(userPhone);
            if (ifText!=null && !ifText.equals("")){
                String[] array = ifText.split("/");
                List<String> list = new ArrayList<>();
                for (String item : array) {
                    list.add(item);
                }
                comment.setTexts(list);
            }
            if (delText!=null && !delText.equals("")){
                String[] array = delText.split("/");
                List<String> list = new ArrayList<>();
                for (String item : array) {
                    list.add(item);
                }
                comment.setDelText(list);
            }
            if (delName!=null && !delName.equals("")){
                String[] array = delName.split("/");
                List<String> list = new ArrayList<>();
                for (String item : array) {
                    list.add(item);
                }
                comment.setDelName(list);
            }

            if (sole!=null && !sole.equals("")){

                comment.setSole(sole);
            }
            if (gender!=null && !gender.equals("")){

                comment.setGender(gender);
            }

            List<Comment> by = commentService.findBy(comment);

            return JSON.toJSONString(by);
        }catch (Exception e){
            return "";
        }


    }

    /**
     * 获取当天的全部新评论
     * @param userPhone
     * @param ifText
     * @param delText
     * @param delName
     * @param sole
     * @return
     */
    @GetMapping("/getCommentAllThis")
    public String getCommentAllThis(String userPhone,String ifText,String delText,String delName, String sole,String datathis){
        try{
//            Integer i = usergetCommentMap.get(userPhone);
//            if (i==null){
//                try{
//                    Email_Code.sendMsg("1320136421@qq.com","账号开始运行："+userPhone, "运行:"+userPhone);
//
//                }catch (Exception e){
//                }
//
//            }
            Comment comment = new Comment();
            comment.setUserId(userPhone);
            if (ifText!=null && !ifText.equals("")){
                String[] array = ifText.split("/");
                List<String> list = new ArrayList<>();
                for (String item : array) {
                    list.add(item);
                }
                comment.setTexts(list);
            }
            if (delText!=null && !delText.equals("")){
                String[] array = delText.split("/");
                List<String> list = new ArrayList<>();
                for (String item : array) {
                    list.add(item);
                }
                comment.setDelText(list);
            }
            if (delName!=null && !delName.equals("")){
                String[] array = delName.split("/");
                List<String> list = new ArrayList<>();
                for (String item : array) {
                    list.add(item);
                }
                comment.setDelName(list);
            }

            if (sole!=null && !sole.equals("")){

                comment.setSole(sole);
            }

            if (datathis!=null && !datathis.equals("")){

                comment.setDatathis(datathis);
            }

            List<Comment> by = commentService.findByAllThis(comment);

            return JSON.toJSONString(by);
        }catch (Exception e){
            return "";
        }


    }

    @GetMapping("/getCommentByUserXhs")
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
