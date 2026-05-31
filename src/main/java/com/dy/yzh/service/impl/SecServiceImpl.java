package com.dy.yzh.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.domain.Author;
import com.dy.yzh.service.SecService;
import com.dy.yzh.utils.DouYinUtil;
import com.dy.yzh.utils.JavaUtil;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class SecServiceImpl implements SecService {
    @Override
    public String addAwemeBySec(String secUserId) {
        String secAweme = DouYinUtil.getSecAweme(secUserId);
        JSONObject jsonObject = JSONObject.parseObject(secAweme);
        JSONArray awemeList = jsonObject.getJSONArray("aweme_list");
        for (Object o : awemeList) {
            JSONObject obj = JSONObject.parseObject(o.toString());
            String awemeId = obj.getString("aweme_id");
            String desc = obj.getString("desc");
            String createTime = JavaUtil.timeToDate(Integer.valueOf(obj.getString("create_time")));

            // 作者消息
            // 关注数量
            String followingCount = obj.getString("following_count");
            // 粉丝数量
            String followerCount = obj.getString("follower_count");
            // 作品数量
            String awemeCount = obj.getString("aweme_count");
            // 获赞
            String totalFavorited = obj.getString("total_favorited");
            // 作者名称
            String nickname = obj.getString("nickname");
            // uid
            String uid = obj.getString("uid");
            // 头像
            String heads = obj.getJSONArray("url_list").getString(0);
            String id = String.valueOf(UUID.randomUUID()).replaceAll("-","");

            Author author = new Author();
            author.setId(id);
            author.setAwemeCount(awemeCount);
            author.setHeads(heads);
            author.setNickname(nickname);
            author.setUid(uid);
            author.setFollowerCount(followerCount);
            author.setFollowingCount(followingCount);
            author.setTotalFavorited(totalFavorited);
        }
        return null;
    }
}
