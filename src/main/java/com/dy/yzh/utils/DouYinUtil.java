package com.dy.yzh.utils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.Schedule.ScheduleTask;
import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Comment;
import org.apache.commons.lang.StringUtils;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.*;

public class DouYinUtil {
    static String toUid="http://47.119.20.222:9890/test.html?uid=";


    // 获取抖音视频id/作者id
    public static String getTvId(String url){
        try {
            URL Url = new URL(url);
            HttpURLConnection conn = (HttpURLConnection) Url.openConnection();
            conn.getResponseCode();
            String realUrl = conn.getURL().toString();//跳转后所返回的链接
            String id = StringUtils.substringBefore(StringUtils.substringBefore(realUrl, "/?"),"?");
            id = StringUtils.substringAfterLast(id, "/");
            return id;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public static String getXB(String datas){
        JSONObject param = new JSONObject();
        param.put("datas",datas);
        param.put("ua","Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
        String xB = HttpClientUtil.doPost("http://localhost:9890/api", param);
        return xB;
    }

    public static String getAB(String datas){
        JSONObject param = new JSONObject();
        param.put("datas",datas);
        param.put("ua","Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
        param.put("url",datas);
        String aB = HttpClientUtil.doPost("http://localhost:9890/apiab", param);
        return aB;
    }

    public static JSONArray getCommentByKey(String key,Integer i){
        try{
            JSONArray comments = new JSONArray();
            for (int j = 0; j < i; j++) {
                LinkedHashMap<String,String> map = new LinkedHashMap<>();
                map.put("device_platform","webapp");
                map.put("aid","6383");
                map.put("channel","channel_pc_web");
                map.put("search_channel","aweme_general");
                map.put("sort_type","0");
                map.put("publish_time","0");
                map.put("keyword", URLEncoder.encode(key));
                map.put("search_source","normal_search");
                map.put("query_correct_type","1");
                map.put("is_filter_search","0");
                map.put("from_group_id","");
                map.put("offset", String.valueOf(j*30));
                map.put("count","30");
                map.put("pc_client_type","1");
                map.put("version_code","190600");
                map.put("version_name","19.6.0");
                map.put("cookie_enabled","true");
                map.put("screen_width","1680");
                map.put("screen_height","1050");
                map.put("browser_language","zh-CN");
                map.put("browser_platform","MacIntel");
                map.put("browser_name","Chrome");
                map.put("browser_version","122.0.0.0");
                map.put("browser_online","true");
                map.put("engine_name","Blink");
                map.put("engine_version","122.0.0.0");
                map.put("os_name","Mac+OS");
                map.put("os_version","10.15.7");
                map.put("cpu_core_num","2");
                map.put("device_memory","8");
                map.put("platform","PC");
                map.put("downlink","10");
                map.put("effective_type","4g");
                map.put("round_trip_time","50");
                map.put("webid","7310467288313972251");
//                map.put("msToken","tbZNMi2HyCgOYnkvyMw7cod8o3magVjnzKnBhQM3B7WUcfpdt6ILc4hkJptU5-ZqsTf16Z-RvnBjqlt-AeNz5Ev7vPCFOfltTZHYYoSYFB-FdqTSDb8=");
                String xBogus = DouYinUtil.getXB(map.toString().replaceAll("\\{", "").replaceAll("\\}", "").replaceAll(", ", "&"));
                map.put("X-Bogus",xBogus);
                String s = HttpClientUtil.doGetAwemeAll("https://www.douyin.com/aweme/v1/web/general/search/single/", map);
                JSONArray s1 = JSONObject.parseObject(s).getJSONArray("data");
                if (s1 != null) {
                    comments.addAll(JSONObject.parseObject(s).getJSONArray("data"));
                } else {
                    break;
                }
            }
            return comments;
        }catch (Exception e){
            throw new RuntimeException("搜索视频抖音接口请求问题！");
        }


    }
    public static JSONObject getAwemeInfo(String awemeId) throws InterruptedException {

        // 发送get请求
        String s = HttpClientUtil.doGet("https://www.douyin.com/discover?modal_id="+awemeId);
        System.out.println(s);
        String nickname =  StringUtils.substringBetween(s, "\\\"nickname\\\":\\\"", "\\\",");
        String desc =  StringUtils.substringBetween(s, "\\\"desc\\\":\\\"", "\\\",");

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("nickname",nickname);
        jsonObject.put("desc",desc);
        return jsonObject;
    }

//    public static String getAwemeInfo(String awemeId) throws InterruptedException {
//        LinkedHashMap<String,String> map = new LinkedHashMap<>();
//        map.put("device_platform","webapp");
//        map.put("aid","6383");
//        map.put("channel","channel_pc_web");
//        map.put("aweme_id",awemeId);
//        map.put("pc_client_type","1");
//        map.put("version_code","190500");
//        map.put("version_name","19.5.0");
//        map.put("cookie_enabled","true");
//        map.put("screen_width","1440");
//        map.put("screen_height","900");
//        map.put("browser_language","zh-CN");
//        map.put("browser_platform","MacIntel");
//        map.put("browser_name","Chrome");
////        map.put("browser_version","120.0.0.0");
//        map.put("browser_online","true");
//        map.put("engine_name","Blink");
////        map.put("engine_version","120.0.0.0");
//        map.put("os_name","Mac+OS");
//        map.put("os_version","10.15.7");
////        map.put("cpu_core_num","4");
//        map.put("device_memory","8");
//        map.put("platform","PC");
////        map.put("downlink","10");
//        map.put("effective_type","4g");
//        map.put("browser_version","121.0.0.0");
//        map.put("engine_version","121.0.0.0");
//        map.put("cpu_core_num","4");
//        map.put("downlink","10");
//        map.put("round_trip_time","100");
////        map.put("webid","7310467288313972251");
//        map.put("msToken","FDTpnFF1TfQaLfJCD1i050XtEmgwlz0CVarH4tA8UBDzes2n-GtyY34VYWLSCnR7Sl6oi7kWJ66VFnQ7LRj2TmrDNwHEQbVSQ6VronmXJc2m0-LGfQ==");
//
//        // 发送get请求
//        String s = HttpClientUtil.doGetCookie("https://www.douyin.com/aweme/v1/web/aweme/detail", map);
//        return s;
//    }

    public static void main(String[] args) {
        Date date = new Date();
        SimpleDateFormat dateFormat= new SimpleDateFormat("yyyy-MM-dd :hh:mm:ss");
        System.out.println("开始时间");
        System.out.println(dateFormat.format(date));

//        System.out.println(getComment2("7327500765516385546"));
        Date date2 = new Date();
        SimpleDateFormat dateFormat2= new SimpleDateFormat("yyyy-MM-dd :hh:mm:ss");
        System.out.println("结束时间");
        System.out.println(dateFormat2.format(date2));
    }

    /**
     * 获取视频评论
     * @param awemeId   视频id
     * @return
     */
    public static List<String> getComment(String awemeId){
        LinkedHashMap<String,String> map = new LinkedHashMap<>();
        map.put("device_platform","webapp");
        map.put("aid","6383");
        map.put("channel","channel_pc_web");
        map.put("aweme_id",awemeId);
        map.put("cursor","0");
        map.put("count","50");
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
        map.put("cpu_core_num","4");
        map.put("device_memory","8");
        map.put("platform","PC");
        map.put("downlink","1.65");
        map.put("effective_type","4g");
        map.put("round_trip_time","50");
        map.put("webid","7310467288313972251");
        String xBogus = DouYinUtil.getXB(map.toString().replaceAll("\\{","").replaceAll("\\}","").replaceAll(", ","&"));
        map.put("X-Bogus",xBogus);
        String commentStr = HttpClientUtil.doMsgGet("https://www.douyin.com/aweme/v1/web/comment/list/", map);
        JSONArray comments = JSONObject.parseObject(commentStr).getJSONArray("comments");
        Integer createTimeMax = 0;
        Integer createTimeMax2 = 0;
        Integer createTimeMax3 = 0;
        Integer createTimeMax4 = 0;
        List<String> shortIdList = new ArrayList<>();
        for (Object comment : comments) {
            JSONObject jsonObject = JSONObject.parseObject(String.valueOf(comment));
            String text = jsonObject.getString("text");
            Integer createTime = jsonObject.getInteger("create_time");
            JSONObject user = jsonObject.getJSONObject("user");
            if (createTimeMax == 0 ) {
                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
                createTimeMax = createTime;
            }else if (createTime>createTimeMax){
                shortIdList.set(0,JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
                createTimeMax = createTime;
            }
        }
        for (Object comment : comments) {
            JSONObject jsonObject = JSONObject.parseObject(String.valueOf(comment));
            String text = jsonObject.getString("text");
            Integer createTime = jsonObject.getInteger("create_time");
            JSONObject user = jsonObject.getJSONObject("user");
            if (createTimeMax2 == 0 && !createTime.equals(createTimeMax)) {
                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
                createTimeMax2 = createTime;
            }else if (createTime>createTimeMax2 && !createTime.equals(createTimeMax)){
                shortIdList.set(1,JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");

                createTimeMax2 = createTime;
            }
        }

        for (Object comment : comments) {
            JSONObject jsonObject = JSONObject.parseObject(String.valueOf(comment));
            String text = jsonObject.getString("text");
            Integer createTime = jsonObject.getInteger("create_time");
            JSONObject user = jsonObject.getJSONObject("user");
            if (createTimeMax3 == 0 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)) {
                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
                createTimeMax3 = createTime;
            }else if (createTime>createTimeMax3 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)){
                shortIdList.set(2,JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");

                createTimeMax3 = createTime;
            }
        }
        for (Object comment : comments) {
            JSONObject jsonObject = JSONObject.parseObject(String.valueOf(comment));
            String text = jsonObject.getString("text");
            Integer createTime = jsonObject.getInteger("create_time");
            JSONObject user = jsonObject.getJSONObject("user");
            if (createTimeMax4 == 0 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)&& !createTime.equals(createTimeMax3)) {
                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
                createTimeMax4 = createTime;
            }else if (createTime>createTimeMax4 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)&& !createTime.equals(createTimeMax3)){
                shortIdList.set(3,JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
                createTimeMax4 = createTime;
            }
        }
        // 获取到最新五条评论
        return shortIdList;
    }
    public static Integer getCont(Aweme aweme) throws InterruptedException {
        JSONArray comments = new JSONArray();
        LinkedHashMap<String, String> map = new LinkedHashMap<>();
        map.put("device_platform", "webapp");
        map.put("aid", "6383");
        map.put("channel", "channel_pc_web");
        map.put("aweme_id", aweme.getAwemeId());
        map.put("cursor", "0");
        map.put("count", "1");
        map.put("item_type", "0");
        map.put("insert_ids", "");
        map.put("whale_cut_token", "");
        map.put("cut_version", "1");
        map.put("rcFT", "");
        map.put("pc_client_type", "1");
        map.put("version_code", "170400");
        map.put("version_name", "17.4.0");
        map.put("cookie_enabled", "true");
        map.put("screen_width", "1440");
        map.put("screen_height", "900");
        map.put("browser_language", "zh-CN");
        map.put("browser_platform", "MacIntel");
        map.put("browser_name", "Chrome");
        map.put("browser_version", "121.0.0.0");
        map.put("browser_online", "true");
        map.put("engine_name", "Blink");
        map.put("engine_version", "121.0.0.0");
        map.put("os_name", "Mac+OS");
        map.put("os_version", "10.15.7");
        map.put("cpu_core_num", "2");
        map.put("device_memory", "8");
        map.put("platform", "PC");
        map.put("downlink", "10");
        map.put("effective_type", "4g");
        map.put("round_trip_time", "50");
//            map.put("webid","7310467288313972251");
        String xBogus = DouYinUtil.getXB(map.toString().replaceAll("\\{", "").replaceAll("\\}", "").replaceAll(", ", "&"));
        map.put("X-Bogus", xBogus);
        String commentStr = HttpClientUtil.doMsgGetCookie("https://www.douyin.com/aweme/v1/web/comment/list/", map);
        return Integer.valueOf(StringUtils.substringBetween(commentStr,"item_comment_total\":",","));
    }

    /**
     * 用户主页
     * @param secId
     * @return
     * @throws InterruptedException
     */
    public static String getUserInfo(String secId) throws InterruptedException {
        JSONArray comments = new JSONArray();
        LinkedHashMap<String, String> map = new LinkedHashMap<>();
//        map.put("aid", "6383");
//
//        map.put("sec_user_id", secId);
//            map.put("webid","7310467288313972251")
        String commentStr = HttpClientUtil.doUserInfoGet("https://www.douyin.com/user/"+secId, map);
        int lastAIndex = commentStr.lastIndexOf("gender");
        if (lastAIndex != -1) {
            String result = commentStr.substring(lastAIndex + 1);
            String ggg = result.substring(8, 9);
            return ggg;
        }
//        JSONObject jsonObject = JSONObject.parseObject(commentStr);
//        Integer gender = jsonObject.getJSONObject("user").getInteger("gender");
        return "0";
    }


    /**
     * 根据作者获取视频集
     * @param secUserId
     * @return
     */
    public static String getSecAweme(String secUserId) {
        LinkedHashMap<String, String> map = new LinkedHashMap<>();
        map.put("device_platform", "webapp");
        map.put("aid", "6383");
        map.put("channel", "channel_pc_web");
        map.put("sec_user_id", secUserId);
        map.put("max_cursor", "0");
        map.put("locate_query", "false");
        map.put("show_live_replay_strategy", "1");
        map.put("need_time_list", "1");
        map.put("time_list_query", "0");
        map.put("whale_cut_token", "");
        map.put("cut_version", "1");
        map.put("count", "18");
        map.put("publish_video_strategy_type", "2");
        map.put("pc_client_type", "1");
        map.put("version_code", "290100");
        map.put("version_name", "29.1.0");
        map.put("cookie_enabled", "true");
        map.put("screen_width", "1440");
        map.put("screen_height", "900");
        map.put("browser_language", "zh-CN");
        map.put("browser_platform", "MacIntel");
        map.put("browser_name", "Chrome");
        map.put("browser_version", "123.0.0.0");
        map.put("browser_online", "true");
        map.put("engine_name", "Blink");
        map.put("engine_version", "123.0.0.0");
        map.put("os_name", "Mac+OS");
        map.put("os_version", "10.15.7");
        map.put("cpu_core_num", "2");
        map.put("device_memory", "8");
        map.put("platform", "PC");
        map.put("downlink", "10");
        map.put("effective_type", "4g");
        map.put("round_trip_time", "50");
//            map.put("webid","7310467288313972251");
        String xBogus = DouYinUtil.getXB(map.toString().replaceAll("\\{", "").replaceAll("\\}", "").replaceAll(", ", "&"));
        map.put("X-Bogus", xBogus);
        String secAweme = HttpClientUtil.doAuthorGet("https://www.douyin.com/aweme/v1/web/aweme/post/", map);


        return secAweme;
    }
    public static String getAuthorInfo(String secUserId) {
        LinkedHashMap<String, String> map = new LinkedHashMap<>();
        map.put("device_platform", "webapp");
        map.put("aid", "6383");
        map.put("channel", "channel_pc_web");
        map.put("publish_video_strategy_type", "2");
        map.put("source", "channel_pc_web");
        map.put("sec_user_id", secUserId);
        map.put("personal_center_strategy", "1");
        map.put("profile_other_record_enable", "1");
        map.put("land_to", "1");

        map.put("update_version_code", "170400");
        map.put("pc_client_type", "1");
        map.put("pc_libra_divert", "Mac");
        map.put("support_h265", "1");
        map.put("support_dash", "1");
        map.put("version_code", "170400");
        map.put("version_name", "17.4.0");
        map.put("cookie_enabled", "true");
        map.put("screen_width", "1440");
        map.put("screen_height", "900");
        map.put("browser_language", "zh-CN");
        map.put("browser_platform", "MacIntel");
        map.put("browser_name", "Chrome");
        map.put("browser_version", "133.0.0.0");
        map.put("browser_online", "true");
        map.put("engine_name", "Blink");
        map.put("engine_version", "133.0.0.0");
        map.put("os_name", "Mac+OS");
        map.put("os_version", "10.15.7");
        map.put("cpu_core_num", "2");
        map.put("device_memory", "8");
        map.put("platform", "PC");
        map.put("downlink", "10");
        map.put("effective_type", "4g");
        map.put("round_trip_time", "50");

//            map.put("webid","7310467288313972251");
        String xBogus = DouYinUtil.getAB(map.toString().replaceAll("\\{", "").replaceAll("\\}", "").replaceAll(", ", "&"));
        map.put("a_bogus", xBogus);
        String secAweme = HttpClientUtil.doAuthorInfoGet(secUserId,"https://www.douyin.com/aweme/v1/web/user/profile/other/", map);


        return secAweme;
    }


            /**
             * 获取视频评论
             * @param
             * @return
             */
    public static List<Comment> getComment2(Aweme aweme,String userId) throws InterruptedException {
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
//            map.put("webid","7310467288313972251");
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
        Integer createTimeMax2 = 0;
        Integer createTimeMax3 = 0;
        Integer createTimeMax4 = 0;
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
                //时间:名称:内容：uid:awemeid:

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
//                try{
//                    String shortId = HttpClientUtil.doTestMsgGet("https://www.douyin.com/user/" + secUid).split("抖音号：<!-- -->")[1].split("<")[0];
//                    comment1.setShortId(shortId);
//                }catch (Exception e){
//                    comment1.setShortId("0");
//                }

                commentList.add(comment1);

//                shortIdList.add(JavaUtil.timeToDate(createTime)+"//"+user.getString("nickname")+"//"+text+"//"+user.getString("uid")+"//");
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
//                try{
//                    String shortId = HttpClientUtil.doTestMsgGet("https://www.douyin.com/user/" + secUid).split("抖音号：<!-- -->")[1].split("<")[0];
//                    comment1.setShortId(shortId);
//                }catch (Exception e){
//                    comment1.setShortId("0");
//                }
                commentList.set(0,comment1);

//                shortIdList.set(0,JavaUtil.timeToDate(createTime)+"//"+user.getString("nickname")+"//"+text+"//"+user.getString("uid")+"//");
                createTimeMax = createTime;
            }
        }
        if (ScheduleTask.map.get(aweme.getId()+userId).equals(msgs.get(0))) {
            return null;
        }else {
            ScheduleTask.map.put(aweme.getId()+userId,msgs.get(0));
        }
//        for (Object comment : comments) {
//            JSONObject jsonObject = JSONObject.parseObject(String.valueOf(comment));
//            String text = jsonObject.getString("text");
//            Integer createTime = jsonObject.getInteger("create_time");
//            JSONObject user = jsonObject.getJSONObject("user");
//            if (createTimeMax2 == 0 && !createTime.equals(createTimeMax)) {
//                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUid+user.getString("uid")+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//                createTimeMax2 = createTime;
//            }else if (createTime>createTimeMax2 && !createTime.equals(createTimeMax)){
//                shortIdList.set(1,JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUid+user.getString("uid")+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//
//                createTimeMax2 = createTime;
//            }
//        }




//        for (Object comment : comments) {
//            JSONObject jsonObject = JSONObject.parseObject(String.valueOf(comment));
//            String text = jsonObject.getString("text");
//            Integer createTime = jsonObject.getInteger("create_time");
//            JSONObject user = jsonObject.getJSONObject("user");
//            if (createTimeMax3 == 0 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)) {
//                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//                createTimeMax3 = createTime;
//            }else if (createTime>createTimeMax3 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)){
//                shortIdList.set(2,JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//
//                createTimeMax3 = createTime;
//            }
//        }
//        for (Object comment : comments) {
//            JSONObject jsonObject = JSONObject.parseObject(String.valueOf(comment));
//            String text = jsonObject.getString("text");
//            Integer createTime = jsonObject.getInteger("create_time");
//            JSONObject user = jsonObject.getJSONObject("user");
//            if (createTimeMax4 == 0 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)&& !createTime.equals(createTimeMax3)) {
//                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//                createTimeMax4 = createTime;
//            }else if (createTime>createTimeMax4 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)&& !createTime.equals(createTimeMax3)){
//                shortIdList.set(3,JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//                createTimeMax4 = createTime;
//            }
//        }
        //
        commentList.get(0).setGender(getUserInfo(commentList.get(0).getSecId()));
        return commentList;
    }

    public static List<Comment> getNewComment(Aweme aweme,String userId) throws InterruptedException {
        JSONArray comments = new JSONArray();
        for (int i = 0; i < 350; i=i+50) {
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
//            map.put("webid","7310467288313972251");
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
        Integer createTimeMax2 = 0;
        Integer createTimeMax3 = 0;
        Integer createTimeMax4 = 0;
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
                //时间:名称:内容：uid:awemeid:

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
//                try{
//                    String shortId = HttpClientUtil.doTestMsgGet("https://www.douyin.com/user/" + secUid).split("抖音号：<!-- -->")[1].split("<")[0];
//                    comment1.setShortId(shortId);
//                }catch (Exception e){
//                    comment1.setShortId("0");
//                }

                commentList.add(comment1);

//                shortIdList.add(JavaUtil.timeToDate(createTime)+"//"+user.getString("nickname")+"//"+text+"//"+user.getString("uid")+"//");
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
//                try{
//                    String shortId = HttpClientUtil.doTestMsgGet("https://www.douyin.com/user/" + secUid).split("抖音号：<!-- -->")[1].split("<")[0];
//                    comment1.setShortId(shortId);
//                }catch (Exception e){
//                    comment1.setShortId("0");
//                }
                commentList.set(0,comment1);

//                shortIdList.set(0,JavaUtil.timeToDate(createTime)+"//"+user.getString("nickname")+"//"+text+"//"+user.getString("uid")+"//");
                createTimeMax = createTime;
            }
        }

//        for (Object comment : comments) {
//            JSONObject jsonObject = JSONObject.parseObject(String.valueOf(comment));
//            String text = jsonObject.getString("text");
//            Integer createTime = jsonObject.getInteger("create_time");
//            JSONObject user = jsonObject.getJSONObject("user");
//            if (createTimeMax2 == 0 && !createTime.equals(createTimeMax)) {
//                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUid+user.getString("uid")+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//                createTimeMax2 = createTime;
//            }else if (createTime>createTimeMax2 && !createTime.equals(createTimeMax)){
//                shortIdList.set(1,JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUid+user.getString("uid")+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//
//                createTimeMax2 = createTime;
//            }
//        }




//        for (Object comment : comments) {
//            JSONObject jsonObject = JSONObject.parseObject(String.valueOf(comment));
//            String text = jsonObject.getString("text");
//            Integer createTime = jsonObject.getInteger("create_time");
//            JSONObject user = jsonObject.getJSONObject("user");
//            if (createTimeMax3 == 0 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)) {
//                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//                createTimeMax3 = createTime;
//            }else if (createTime>createTimeMax3 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)){
//                shortIdList.set(2,JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//
//                createTimeMax3 = createTime;
//            }
//        }
//        for (Object comment : comments) {
//            JSONObject jsonObject = JSONObject.parseObject(String.valueOf(comment));
//            String text = jsonObject.getString("text");
//            Integer createTime = jsonObject.getInteger("create_time");
//            JSONObject user = jsonObject.getJSONObject("user");
//            if (createTimeMax4 == 0 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)&& !createTime.equals(createTimeMax3)) {
//                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//                createTimeMax4 = createTime;
//            }else if (createTime>createTimeMax4 && !createTime.equals(createTimeMax)&& !createTime.equals(createTimeMax2)&& !createTime.equals(createTimeMax3)){
//                shortIdList.set(3,JavaUtil.timeToDate(createTime)+"<br>抖音号："+user.getString("short_id")+"<br>抖音名："+user.getString("nickname")+"<br>内容："+text+"<br><br>");
//                createTimeMax4 = createTime;
//            }
//        }
        //
        commentList.get(0).setGender(getUserInfo(commentList.get(0).getSecId()));
        return commentList;
    }

}
