package com.dy.yzh.utils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.Schedule.ScheduleTask;
import com.dy.yzh.domain.Awemexhs;
import com.dy.yzh.domain.Commentxhs;
import com.dy.yzh.domain.Usercookie;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

@Component
public class XiaoHongUtil {

    static String toUidXhs="http://47.119.20.222:9890/testxhs.html?uid=";

    static String cookie = "";
    /**
     * 获取跳转后的链接
     * @param url
     * @return
     */
    public static String toUrl(String url){
        HttpURLConnection conn = null;
        try {
            conn = (HttpURLConnection) new URL(url).openConnection();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        conn.setInstanceFollowRedirects(false);
        conn.setConnectTimeout(5000);
        return conn.getHeaderField("location");

    }

    public static String getXhsTvId(String url){
        String url1 = toUrl(url);
        String s = StringUtils.substringAfterLast(StringUtils.substringBefore(url1, "?"), "/");
        return s;
    }

    public static String getCommentXs(String data){
        JSONObject param = new JSONObject();
        String s1 = cookie.split("a1=")[1];
        String a1 = s1.substring(0,s1.indexOf(";"));
        param.put("data",data);
        param.put("a1",a1);
        param.put("url","/api/sns/web/v2/comment/page");
        String s = HttpClientUtil.doPost("http://47.119.20.222:9890/apixhs", param);
        return s;
    }

    public static String getAwemeInfoXs(String data){
        JSONObject param = new JSONObject();
        String s1 = cookie.split("a1=")[1];
        String a1 = s1.substring(0,s1.indexOf(";"));
        param.put("data",JSONObject.parseObject(data).toString());
        param.put("a1",a1);
        param.put("url","/api/sns/web/v1/feed");

        String s = HttpClientUtil.doPost("http://47.119.20.222:9890/apixhs", param);
        return s;
    }
    public static String getAwemeInfoXsCommon(String data){
        JSONObject param = new JSONObject();
        String s1 = cookie.split("a1=")[1];
        String a1 = s1.substring(0,s1.indexOf(";"));
        param.put("xs",data);
        param.put("xt","1705589786014");
        param.put("a1",a1);
        String s = HttpClientUtil.doPost("http://localhost:9890/apixhsCommon", param);
        return s;
    }

    public Integer getContXhs(Awemexhs awemexhs, String userId, List<Usercookie> usercookieList,int iii){
//        if (iii>100) {
//            cookie = "abRequestId=c525c01e-5116-511f-8464-9bb40de37d96; webBuild=4.62.3; a1=196529d499eheb3o6veabnyxx3rd5kfrsvhpf4tdl30000388670; webId=9cd26e2bdf2af6dfcc57b35b8e1b2ccf; gid=yjK2JjfW4jM2yjK2Jjf4jh49jdxdDqlKhd0Dxf1IvCCqFUq8f2TiFi888qYYKW88dfyYJ2dd; xsecappid=xhs-pc-web; acw_tc=0a4a9dd317463848862315329e23c9b781be9cf971bed05b66628a92a75d5f; websectiga=16f444b9ff5e3d7e258b5f7674489196303a0b160e16647c6c2b4dcb609f4134; sec_poison_id=e4b75ee9-5577-41ec-80a9-7184644864e3; loadts=1746384913422; web_session=040069b729dc267d6a4a52f0223a4b7e323021; unread={%22ub%22:%2267f9371a000000001c005489%22%2C%22ue%22:%2268060e76000000001202c8be%22%2C%22uc%22:24}";
//        }else{
//            cookie = "a1=196138808088i4t99ms18ybrlqkyvgf1rmgcuuz2m30000231582; webId=0b4ab451d03ee84fed5f4ee399360f33; gid=yjKyqYYJ8yF4yjKyqYY8Y67u8YY349jj6MyYkJ6vDF1ATSq8vhkiy7888Jqy2YJ820ijqSfK; abRequestId=0b4ab451d03ee84fed5f4ee399360f33; web_session=040069b7c739f6245a00d6ed223a4b45438e8b; acw_tc=0a0bb06217463839408798630ee7eb62e3e626c29be8f6b77df0bf228bf679; webBuild=4.62.3; xsecappid=xhs-pc-web; loadts=1746385202113; websectiga=29098a4cf41f76ee3f8db19051aaa60c0fc7c5e305572fec762da32d457d76ae; sec_poison_id=8379dd8d-0e70-4840-91cf-34fc87248097; unread={%22ub%22:%2267fd0f18000000000b0179ed%22%2C%22ue%22:%2267f7c789000000001c034c1d%22%2C%22uc%22:32}";
            cookie = "gid=yYd2D2JWKKlDyYd2D2JWJMC88YAyhTvC7xVMYjlxyqq3DVq8vlqd1d888J2K2Y88YW88JW28; abRequestId=e404bf62-af33-5df4-9359-18a7f0e096ac; a1=195d041ad9ctobdx5j1u88n9dy3tcootf5r9zhse330000868062; webId=802021f649ba4206a1faf2bad500dc7a; webBuild=4.62.3; customer-sso-sid=68c517500500001504346304zhdpqffv7qqofn1s; x-user-id-ad.xiaohongshu.com=67eb87e0000000000d00836a; customerClientId=490839530579620; ares.beaker.session.id=1746346243650016198231; access-token-ad.xiaohongshu.com=customer.leona.AT-68c517500500001504523823qnlputmtkwybsjrn; x-user-id-chengfeng.xiaohongshu.com=67eb87e0000000000d00836a; access-token-chengfeng.xiaohongshu.com=customer.ad_wind.AT-68c517500500263499474913wcphj0ztm8jyyiks; xsecappid=xhs-pc-web; unread={%22ub%22:%2264257e5a00000000110139ad%22%2C%22ue%22:%226441130d0000000013013a32%22%2C%22uc%22:25}; websectiga=2845367ec3848418062e761c09db7caf0e8b79d132ccdd1a4f8e64a11d0cac0d; sec_poison_id=295688fc-73b7-4110-b13f-1ab9f9bc9e6a; acw_tc=0a4a4f2517464075356822628e33ea1aed85c990a1cc9f82616c7639fe78fd; web_session=040069b96c532e3d4637fa582d3a4b0b50bf4f; loadts=1746407569453";
                    //        }
//        for (int i = 0; i < usercookieList.size(); i++) {
//            if (cookie == ""){
//                cookie = usercookieList.get(i).getCookie();
//                break;
//            }else if (cookie.equals(usercookieList.get(i).getCookie())){
//                if (i+1<usercookieList.size()){
//                    cookie = usercookieList.get(i+1).getCookie();
//                }else {
//                    cookie = usercookieList.get(0).getCookie();
//                }
//                break;
//            }
//        }
        // cookie切换
//        if (a1.equals(a11)){
//            a1 = a12;
//            cookie = cookie2;
//        }else {
//            a1 = a11;
//            cookie = cookie1;
//        }


        String awemeInfoXhs = "";
        String s = "";
        try{
            awemeInfoXhs = getAwemeInfoXhs(awemexhs.getAwemeId(),awemexhs.getXsecToken());
            s = JSONObject.parseObject(awemeInfoXhs).getJSONObject("data").getJSONArray("items").getJSONObject(0).getJSONObject("note_card").getJSONObject("interact_info").getString("comment_count");

        }catch (Exception e){
            awemeInfoXhs = getAwemeInfoXhs(awemexhs.getAwemeId(),awemexhs.getXsecToken());
            s = JSONObject.parseObject(awemeInfoXhs).getJSONObject("data").getJSONArray("items").getJSONObject(0).getJSONObject("note_card").getJSONObject("interact_info").getString("comment_count");
        }
        return Integer.valueOf(s);
    }

    public static String getAwemeInfoXhs(String awemeId,String xsecToken){
        JSONArray jsonArray = new JSONArray();
        jsonArray.add("jpg");
        jsonArray.add("webp");
        jsonArray.add("avif");

        JSONObject object = new JSONObject();
        object.put("need_body_topic","1");

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("source_note_id",awemeId);
        jsonObject.put("image_formats",jsonArray);
        jsonObject.put("extra",object);
        jsonObject.put("xsec_source","pc_feed");
        jsonObject.put("xsec_token",xsecToken);
        String s = HttpClientUtil.doPostJsonXhsAwemeInfo("https://edith.xiaohongshu.com/api/sns/web/v1/feed", jsonObject.toJSONString());
        return s;
    }


    public static List<Commentxhs> getCommentXhs(Awemexhs awemexhs,int count,String userIdd){
        JSONArray comments = new JSONArray();
        String cursor = "";
        // 一次10条
        for (int i = 0; i < count; i++) {
            LinkedHashMap<String,String> map = new LinkedHashMap<>();
            map.put("note_id",awemexhs.getAwemeId());
            map.put("cursor",cursor);
            map.put("top_comment_id","");
            map.put("image_formats","jpg,webp,avif");
            map.put("xsec_token",awemexhs.getXsecToken());
            String s = HttpClientUtil.doMsgGetXhs("https://edith.xiaohongshu.com/api/sns/web/v2/comment/page", map);
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            JSONObject data = JSONObject.parseObject(s).getJSONObject("data");
            // 获取后面评论抖参数
            cursor = data.getString("cursor");
            JSONArray comments1 = data.getJSONArray("comments");

            if (comments1 != null) {
                comments.addAll(comments1);
            } else {
                break;
            }
        }

        Integer createTimeMax = 0;
        Integer createTimeMax2 = 0;
        Integer createTimeMax3 = 0;
        Integer createTimeMax4 = 0;

        List<String> shortIdList = new ArrayList<>();
        List<String> msgs = new ArrayList<>();
        List<Commentxhs> commentxhsList = new ArrayList<>();
        for (Object comment : comments) {
            JSONObject commentObject = JSONObject.parseObject(comment.toString());
            // 评论时间
            Integer createTime = Math.toIntExact(commentObject.getLong("create_time")/1000);
            JSONObject userInfo = commentObject.getJSONObject("user_info");
            // 评论内容
            String content = commentObject.getString("content");
            // 用户id
            String userId = userInfo.getString("user_id");
            // 用户名
            String nickname = userInfo.getString("nickname");

            Commentxhs commentxhs = new Commentxhs();
            commentxhs.setUserId(userIdd);
            if (createTimeMax == 0 ) {
                commentxhs.setText(content);
                commentxhs.setUid(userId);
                commentxhs.setAwemeId(awemexhs.getAwemeId());
                commentxhs.setCreateTime(JavaUtil.timeToDate(createTime));
                commentxhs.setNickname(nickname);

                msgs.add(content);
//                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUidXhs+userId+"<br>小红书名："+nickname+"<br>内容："+content+"<br><br>");
                commentxhsList.add(commentxhs);
                createTimeMax = createTime;
            }else if (createTime>createTimeMax){
                commentxhs.setText(content);
                commentxhs.setUid(userId);
                commentxhs.setAwemeId(awemexhs.getAwemeId());
                commentxhs.setCreateTime(JavaUtil.timeToDate(createTime));
                commentxhs.setNickname(nickname);

                msgs.set(0,content);
//                shortIdList.set(0,JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUidXhs+userId+"<br>小红书名："+nickname+"<br>内容："+content+"<br><br>");
                commentxhsList.set(0,commentxhs);
                createTimeMax = createTime;
            }
        }
        System.out.println(commentxhsList.get(0).getNickname());
        if (ScheduleTask.map.get(awemexhs.getId()+userIdd).equals(msgs.get(0))) {
            return null;
        }else {
            ScheduleTask.map.put(awemexhs.getId()+userIdd,msgs.get(0));
        }

//        for (Object comment : comments) {
//            JSONObject commentObject = JSONObject.parseObject(comment.toString());
//            // 评论时间
//            Integer createTime = Math.toIntExact(commentObject.getLong("create_time")/1000);
//            JSONObject userInfo = commentObject.getJSONObject("user_info");
//            // 评论内容
//            String content = commentObject.getString("content");
//            // 用户id
//            String userId = userInfo.getString("user_id");
//            // 用户名
//            String nickname = userInfo.getString("nickname");
//            if (createTimeMax2 == 0 && !createTime.equals(createTimeMax)) {
//                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUidXhs+userId+"<br>小红书名："+nickname+"<br>评论内容："+content+"<br><br>");
//                createTimeMax2 = createTime;
//            }else if (createTime>createTimeMax2 && !createTime.equals(createTimeMax)){
//                shortIdList.set(1,JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUidXhs+userId+"<br>小红书名："+nickname+"<br>评论内容："+content+"<br><br>");
//
//                createTimeMax2 = createTime;
//            }
//        }
//
//        for (Object comment : comments) {
//            JSONObject commentObject = JSONObject.parseObject(comment.toString());
//            // 评论时间
//            Integer createTime = Math.toIntExact(commentObject.getLong("create_time")/1000);
//            JSONObject userInfo = commentObject.getJSONObject("user_info");
//            // 评论内容
//            String content = commentObject.getString("content");
//            // 用户id
//            String userId = userInfo.getString("user_id");
//            // 用户名
//            String nickname = userInfo.getString("nickname");
//            if (createTimeMax3 == 0 && !createTime.equals(createTimeMax) && !createTime.equals(createTimeMax2)) {
//                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUidXhs+userId+"<br>小红书名："+nickname+"<br>评论内容："+content+"<br><br>");
//                createTimeMax3 = createTime;
//            }else if (createTime>createTimeMax3 && !createTime.equals(createTimeMax) && !createTime.equals(createTimeMax2)){
//                shortIdList.set(2,JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUidXhs+userId+"<br>小红书名："+nickname+"<br>评论内容："+content+"<br><br>");
//
//                createTimeMax3 = createTime;
//            }
//        }
//
//        for (Object comment : comments) {
//            JSONObject commentObject = JSONObject.parseObject(comment.toString());
//            // 评论时间
//            Integer createTime = Math.toIntExact(commentObject.getLong("create_time")/1000);
//            JSONObject userInfo = commentObject.getJSONObject("user_info");
//            // 评论内容
//            String content = commentObject.getString("content");
//            // 用户id
//            String userId = userInfo.getString("user_id");
//            // 用户名
//            String nickname = userInfo.getString("nickname");
//            if (createTimeMax4 == 0 && !createTime.equals(createTimeMax) && !createTime.equals(createTimeMax2) && !createTime.equals(createTimeMax3)) {
//                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUidXhs+userId+"<br>小红书名："+nickname+"<br>评论内容："+content+"<br><br>");
//                createTimeMax4 = createTime;
//            }else if (createTime>createTimeMax3 && !createTime.equals(createTimeMax) && !createTime.equals(createTimeMax2) && !createTime.equals(createTimeMax3)){
//                shortIdList.set(3,JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUidXhs+userId+"<br>小红书名："+nickname+"<br>评论内容："+content+"<br><br>");
//
//                createTimeMax4 = createTime;
//            }
//        }
        return commentxhsList;
    }
}
