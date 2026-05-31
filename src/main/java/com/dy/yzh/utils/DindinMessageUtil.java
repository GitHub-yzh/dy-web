package com.dy.yzh.utils;




import com.alibaba.fastjson.JSONObject;


public class DindinMessageUtil {
    private static final String WEBHOOK_URL = "https://oapi.dingtalk.com/robot/send?access_token=";

    public static String toMessage(String access ,String msg){
        try{
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("msgtype","text");
            JSONObject json = new JSONObject();
            json.put("content","新评论通知\n"+msg);
            jsonObject.put("text",json);
            String s = HttpClientUtil.doPost(WEBHOOK_URL+access, jsonObject);
            return s;
        }catch (Exception e){
            return "";
        }

    }

}
