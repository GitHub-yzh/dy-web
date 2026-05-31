package com.dy.yzh.Schedule;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Comment;
import com.dy.yzh.utils.DouYinUtil;
import com.dy.yzh.utils.HttpClientUtil;
import com.dy.yzh.utils.JavaUtil;
import org.apache.commons.lang.StringUtils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class aa {


    public static List<Comment> getComment2(Aweme aweme, String userId) throws InterruptedException {
        JSONArray comments = new JSONArray();
        for (int i = 0; i < 200; i=i+50) {
            LinkedHashMap<String,String> map = new LinkedHashMap<>();
            map.put("device_platform","webapp");
            map.put("aid","6383");
            map.put("channel","channel_pc_web");
            map.put("aweme_id",aweme.getAwemeId());
            map.put("cursor", String.valueOf(i));
            map.put("count", String.valueOf(i+50));
            map.put("item_type","0");
            map.put("insert_ids","");
            map.put("whale_cut_token","");
            map.put("cut_version","1");
            map.put("rcFT","");
            map.put("pc_client_type","1");
            map.put("version_code","170400");
            map.put("version_name","17.4.0");
            map.put("cookie_enabled","true");
            map.put("screen_width","1440");
            map.put("screen_height","900");
            map.put("browser_language","zh-CN");
            map.put("browser_platform","MacIntel");
            map.put("browser_name","Chrome");
            map.put("browser_version","121.0.0.0");
            map.put("browser_online","true");
            map.put("engine_name","Blink");
            map.put("engine_version","121.0.0.0");
            map.put("os_name","Mac+OS");
            map.put("os_version","10.15.7");
            map.put("cpu_core_num","2");
            map.put("device_memory","8");
            map.put("platform","PC");
            map.put("downlink","10");
            map.put("effective_type","4g");
            map.put("round_trip_time","50");
            String xBogus = DouYinUtil.getXB(map.toString().replaceAll("\\{","").replaceAll("\\}","").replaceAll(", ","&"));
            map.put("X-Bogus",xBogus);
            String commentStr = HttpClientUtil.doMsgGetCookie("https://www.douyin.com/aweme/v1/web/comment/list/", map);
            JSONArray comments1 = JSONObject.parseObject(commentStr).getJSONArray("comments");
            if (comments1 != null) {
                comments.addAll(JSONObject.parseObject(commentStr).getJSONArray("comments"));
            } else {
                break;
            }

        }


        Integer createTimeMax = 0;

        List<Comment> commentList = new ArrayList<>();
//        List<String> shortIdList = new ArrayList<>();
        List<String> msgs = new ArrayList<>();
        for (Object comment : comments) {
            JSONObject jsonObject = JSONObject.parseObject(String.valueOf(comment));
            String text = jsonObject.getString("text");
            String ipLabel = jsonObject.getString("ip_label");
            Integer createTime = jsonObject.getInteger("create_time");
            JSONObject user = jsonObject.getJSONObject("user");
            String uid = user.getString("uid");
            String nickname = user.getString("nickname");
            String secUid = user.getString("sec_uid");
            Comment comment1 = new Comment();
            if (createTimeMax == 0 ) {
                msgs.add(text);


                comment1.setText(text);
                comment1.setUid(uid);
                comment1.setNickname(nickname);
                comment1.setStatus("0");
                comment1.setAwemeId(aweme.getAwemeId());
                comment1.setAuthorId(aweme.getAuthorId());
                comment1.setUserId(userId);
                comment1.setCreateTime(JavaUtil.timeToDate(createTime));
                comment1.setSecId(secUid);
                comment1.setIpLabel(ipLabel);


                commentList.add(comment1);

                createTimeMax = createTime;
            }else if (createTime>createTimeMax){
                msgs.set(0,text);
                comment1.setText(text);
                comment1.setUid(uid);
                comment1.setNickname(nickname);
                comment1.setStatus("0");
                comment1.setAwemeId(aweme.getAwemeId());
                comment1.setAuthorId(aweme.getAuthorId());
                comment1.setUserId(userId);
                comment1.setCreateTime(JavaUtil.timeToDate(createTime));
                comment1.setSecId(secUid);
                comment1.setIpLabel(ipLabel);

                commentList.set(0,comment1);

                createTimeMax = createTime;
            }
        }
        if (ScheduleTask.map.get(aweme.getId()+userId).equals(msgs.get(0))) {
            return null;
        }else {
            ScheduleTask.map.put(aweme.getId()+userId,msgs.get(0));
        }

        //
        return commentList;
    }


















}
