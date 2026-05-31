package com.dy.yzh.utils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.Schedule.ScheduleTask;
import com.dy.yzh.domain.Awemeks;
import com.dy.yzh.domain.Awemexhs;
import com.dy.yzh.domain.Commentks;
import com.dy.yzh.domain.Usercookie;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

@Component
public class KsUtil {
    public static String cookie = "";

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



    public static List<Commentks> getComment(Awemeks awemeks, int count , String userId,List<Usercookie> usercookieList){
        for (int i = 0; i < usercookieList.size(); i++) {
            if (cookie == ""){
                cookie = usercookieList.get(i).getCookie();
                break;
            }else if (cookie.equals(usercookieList.get(i).getCookie())){
                if (i+1<usercookieList.size()){
                    cookie = usercookieList.get(i+1).getCookie();
                }else {
                    cookie = usercookieList.get(0).getCookie();
                }
                break;
            }
        }
        String pcursor = "";
        JSONArray comments = new JSONArray();
        for (int i = 0; i < count; i++) {
            JSONObject map = new JSONObject();
            map.put("operationName","commentListQuery");
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("photoId",awemeks.getAwemeId());
            jsonObject.put("pcursor",pcursor);
            map.put("variables",jsonObject);
            map.put("query","query commentListQuery($photoId: String, $pcursor: String) {  visionCommentList(photoId: $photoId, pcursor: $pcursor) {    commentCount    pcursor    rootComments {      commentId      authorId      authorName      content      headurl      timestamp      likedCount      realLikedCount      liked      status      authorLiked      subCommentCount      subCommentsPcursor      subComments {        commentId        authorId        authorName        content        headurl        timestamp        likedCount        realLikedCount        liked        status        authorLiked        replyToUserName        replyTo        __typename      }      __typename    }    __typename  }}");
            String s = HttpClientKsUtil.doPost("https://www.kuaishou.com/graphql", map);
            JSONObject datas = JSONObject.parseObject(s);
            JSONObject data = datas.getJSONObject("data");
            JSONObject visionCommentList = data.getJSONObject("visionCommentList");
            String string = visionCommentList.getString("pcursor");
            pcursor = string;
            JSONArray rootComments = visionCommentList.getJSONArray("rootComments");
            if (rootComments != null) {
                comments.addAll(rootComments);
            } else {
                break;
            }
        }

        Integer createTimeMax = 0;
        List<String> msgs = new ArrayList<>();
        List<Commentks> commentksList = new ArrayList<>();

        for (Object comment : comments) {
            JSONObject commentObj = JSONObject.parseObject(String.valueOf(comment));
            // ks用户id
            String authorId = commentObj.getString("authorId");
            String authorName = commentObj.getString("authorName");
            String content = commentObj.getString("content");
            Integer timestamp = Math.toIntExact(commentObj.getLong("timestamp")/1000);
            Commentks commentks1=new Commentks();
            if (createTimeMax == 0 ) {
                commentks1.setText(content);
                commentks1.setUid(authorId);
                commentks1.setAwemeId(awemeks.getAwemeId());
                commentks1.setCreateTime(JavaUtil.timeToDate(timestamp));
                commentks1.setNickname(authorName);

                msgs.add(content);
//                shortIdList.add(JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUidXhs+userId+"<br>小红书名："+nickname+"<br>内容："+content+"<br><br>");
                commentksList.add(commentks1);
                createTimeMax = timestamp;
            }else if (timestamp>createTimeMax){
                commentks1.setText(content);
                commentks1.setUid(authorId);
                commentks1.setAwemeId(awemeks.getAwemeId());
                commentks1.setCreateTime(JavaUtil.timeToDate(timestamp));
                commentks1.setNickname(authorName);

                msgs.set(0,content);
//                shortIdList.set(0,JavaUtil.timeToDate(createTime)+"<br>跳转用户主页："+toUidXhs+userId+"<br>小红书名："+nickname+"<br>内容："+content+"<br><br>");
                commentksList.set(0,commentks1);
                createTimeMax = timestamp;
            }
        }

        if (ScheduleTask.mapKs.get(awemeks.getId()+userId).equals(msgs.get(0))) {
            return null;
        }else {
            ScheduleTask.mapKs.put(awemeks.getId()+userId,msgs.get(0));
        }



        return commentksList;
    }

    public static Integer getCommentCont(String awemeId,List<Usercookie> usercookieList){
        try{

            for (int i = 0; i < usercookieList.size(); i++) {
                if (cookie == ""){
                    cookie = usercookieList.get(i).getCookie();
                    break;
                }else if (cookie.equals(usercookieList.get(i).getCookie())){
                    if (i+1<usercookieList.size()){
                        cookie = usercookieList.get(i+1).getCookie();
                    }else {
                        cookie = usercookieList.get(0).getCookie();
                    }
                    break;
                }
            }
            JSONObject map = new JSONObject();
            map.put("operationName","commentListQuery");
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("photoId",awemeId);
            jsonObject.put("pcursor","");
            map.put("variables",jsonObject);
            map.put("query","query commentListQuery($photoId: String, $pcursor: String) {  visionCommentList(photoId: $photoId, pcursor: $pcursor) {    commentCount    pcursor    rootComments {      commentId      authorId      authorName      content      headurl      timestamp      likedCount      realLikedCount      liked      status      authorLiked      subCommentCount      subCommentsPcursor      subComments {        commentId        authorId        authorName        content        headurl        timestamp        likedCount        realLikedCount        liked        status        authorLiked        replyToUserName        replyTo        __typename      }      __typename    }    __typename  }}");
            String s = HttpClientKsUtil.doPost("https://www.kuaishou.com/graphql", map);
            JSONObject datas = JSONObject.parseObject(s);
            JSONObject data = datas.getJSONObject("data");
            JSONObject visionCommentList = data.getJSONObject("visionCommentList");
            Integer commentCount = visionCommentList.getInteger("commentCount");
            return commentCount;
        }catch (Exception e){
            throw new RuntimeException("获取总评论数量失败！");
        }
    }

}