package com.dy.yzh.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.domain.Author;
import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.User;
import com.dy.yzh.mapper.AuthorMapper;
import com.dy.yzh.mapper.AwemeMapper;
import com.dy.yzh.mapper.UserMapper;
import com.dy.yzh.service.AuthorService;
import com.dy.yzh.utils.DouYinUtil;
import com.dy.yzh.utils.Email_Code;
import com.dy.yzh.utils.JWTUtil;
import com.dy.yzh.utils.JavaUtil;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorMapper authorMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private AwemeMapper awemeMapper;


    /**
     * 单条添加
     */
    @Override
    @Transactional
    public void add(String url,String token) {
        String url1 = StringUtils.substringAfter(url, "https://");
        String urlTwo = StringUtils.substringBefore(url1, "/");
        url1 = "https://" + urlTwo + "/" + StringUtils.substringBefore(StringUtils.substringAfter(url1, "/"), "/") + "/";

        String secId = DouYinUtil.getTvId(url1);
        if ("".equals(secId)) {
            throw new RuntimeException("作者链接错误！");
        }
        String name = JWTUtil.getTokenInfo(token).get("name").asString();
        User user = userMapper.selectUserByuserPhone(name);

        String authorAwemesun = user.getAuthorAwemesun();
        String secAweme = DouYinUtil.getSecAweme(secId);
        JSONObject jsonObject = JSONObject.parseObject(secAweme);
        JSONArray awemeList = jsonObject.getJSONArray("aweme_list");
        if (awemeList.size() == 0) {
            throw new RuntimeException("作者没有发布视频，监控失败！");
        }

        List<Aweme> awemes = new ArrayList<>();
        Author author = new Author();
        author.setSecId(secId);
        int ii = 1;
        for (Object o : awemeList) {
            if (ii>=Integer.parseInt(authorAwemesun)) {
                break;
            }
            ii = ii+1;

            JSONObject obj = JSONObject.parseObject(o.toString());
            String awemeId = obj.getString("aweme_id");
            String desc = obj.getString("desc");
            String createTime = JavaUtil.timeToDate(Integer.valueOf(obj.getString("create_time")));
            // 作者名称
            JSONObject jsonObject1 = obj.getJSONObject("author");
            String nickname = jsonObject1.getString("nickname");
            // uid
            String uid = jsonObject1.getString("uid");
            String idid = String.valueOf(UUID.randomUUID()).replaceAll("-","");

            Aweme aweme = new Aweme();
            aweme.setId(idid);
            aweme.setAuthorId(uid);
            // 作者监控自动添加
            aweme.setAwemeType("2");
            aweme.setAwemeId(awemeId);
            aweme.setAwemeName(nickname);
            aweme.setAwemeTitle(desc);
            aweme.setUserId(name);
            awemes.add(aweme);

            // 作者消息
            // 关注数量
            String followingCount = jsonObject1.getString("following_count");
            // 粉丝数
            String followerCount = jsonObject1.getString("follower_count");
            // 作品数量
            String awemeCount = jsonObject1.getString("aweme_count");
            // 获赞
            String totalFavorited = jsonObject1.getString("total_favorited");

            // 头像
            String heads = jsonObject1.getJSONObject("avatar_thumb").getJSONArray("url_list").getString(0);

            author.setAwemeCount(awemeCount);
            author.setHeads(heads);
            author.setNickname(nickname);
            author.setUid(uid);
            author.setFollowerCount(followerCount);
            author.setFollowingCount(followingCount);
            author.setTotalFavorited(totalFavorited);
        }

        // 判断作者是否已被监控
        // 查询对应博主
        Author authorByUser = new Author();
        authorByUser.setUserId(name);
        List<Author> by = authorMapper.findBy(authorByUser);
        for (Author author1 : by) {
            if (author1.getUid().equals(author.getUid())) {
                throw new RuntimeException("已经监控过了!");
            }
        }
        String id = String.valueOf(UUID.randomUUID()).replaceAll("-","");
        author.setId(id);
        // 查询用户监控数量是否上限

        String authorSun = user.getAuthorSun();
        if (by.size() >= Integer.parseInt(authorSun)) {
            throw new RuntimeException("监控作者数量上线!");
        }

        //添加
        author.setUserId(name);
        author.setId(String.valueOf(UUID.randomUUID()).replaceAll("-",""));
        authorMapper.insert(author);

        //
        for (Aweme aweme : awemes) {
            // 视频是否已经添加
            Aweme awemeSelect = new Aweme();
            awemeSelect.setUserId(aweme.getUserId());
            awemeSelect.setAwemeId(aweme.getAwemeId());
            Aweme aweme1 = awemeMapper.selectAwemeByUserAndAwemeId(awemeSelect);
            if (aweme1 != null) {
                continue;
            }
            awemeMapper.addAweme(aweme);
        }
    }

    @Override
    public void fans(String url) {

        String url1 = StringUtils.substringAfter(url, "https://");
        String urlTwo = StringUtils.substringBefore(url1, "/");
        url1 = "https://" + urlTwo + "/" + StringUtils.substringBefore(StringUtils.substringAfter(url1, "/"), "/") + "/";

        String secId = DouYinUtil.getTvId(url1);
        DouYinUtil.getAuthorInfo(secId);

    }

    /**
     * 作者更新视频添加，追加
     */
    @Override
    @Transactional(isolation = Isolation.READ_UNCOMMITTED)
    public void authorNewAwemeAdd(Author author,User user) {
        String secId = author.getSecId();
        String secAweme = DouYinUtil.getSecAweme(secId);
        JSONObject jsonObject = JSONObject.parseObject(secAweme);
        JSONArray awemeList = jsonObject.getJSONArray("aweme_list");
        if (awemeList.size() == 0) {
            throw new RuntimeException("作者没有发布视频，监控失败！");
        }

        List<Aweme> awemes = new ArrayList<>();
        String userPhone = user.getUserPhone();
        int ii = 1;
        for (Object o : awemeList) {
            if (ii>=Integer.parseInt(user.getAuthorAwemesun())) {
                break;
            }
            ii = ii+1;

            JSONObject obj = JSONObject.parseObject(o.toString());
            String awemeId = obj.getString("aweme_id");
            String desc = obj.getString("desc");
            String createTime = JavaUtil.timeToDate(Integer.valueOf(obj.getString("create_time")));
            // 作者名称
            JSONObject jsonObject1 = obj.getJSONObject("author");
            String nickname = jsonObject1.getString("nickname");
            // uid
            String uid = jsonObject1.getString("uid");
            Integer isTop = jsonObject1.getInteger("is_top");
            String idid = String.valueOf(UUID.randomUUID()).replaceAll("-","");

            Aweme aweme = new Aweme();
            aweme.setId(idid);
            aweme.setAuthorId(uid);
            // 作者监控自动添加
            aweme.setAwemeType("2");
            aweme.setAwemeId(awemeId);
            aweme.setAwemeName(nickname);
            aweme.setAwemeTitle(desc);
            aweme.setUserId(userPhone);
            awemes.add(aweme);

            // 作者消息
            // 关注数量
            String followingCount = jsonObject1.getString("following_count");
            // 粉丝数
            String followerCount = jsonObject1.getString("follower_count");
            // 作品数量
            String awemeCount = jsonObject1.getString("aweme_count");
            // 获赞
            String totalFavorited = jsonObject1.getString("total_favorited");

            // 头像
            String heads = jsonObject1.getJSONObject("avatar_thumb").getJSONArray("url_list").getString(0);

            author.setAwemeCount(awemeCount);
            author.setHeads(heads);
            author.setNickname(nickname);
            author.setUid(uid);
            author.setFollowerCount(followerCount);
            author.setFollowingCount(followingCount);
            author.setTotalFavorited(totalFavorited);
        }

        for (Aweme aweme : awemes) {

            // 视频是否已经添加
            Aweme awemeSelect = new Aweme();
            awemeSelect.setUserId(aweme.getUserId());
            awemeSelect.setAwemeId(aweme.getAwemeId());
            Aweme aweme1 = awemeMapper.selectAwemeByUserAndAwemeId(awemeSelect);
            if (aweme1 != null) {
                continue;
            }
            awemeMapper.addAweme(aweme);
            // 监控提醒
            try {
                Email_Code.sendMsg(user.getUserMail(),"跳转视频：<br>"+"http://47.119.20.222:9890/aweme.html?awemeId="+aweme.getAwemeId()+"<br>"+aweme.getAwemeTitle(), "视频触发");
            } catch (Exception e) {
                throw new RuntimeException("发送邮箱失败！！！");
            }
        }

        Aweme awemeObj = new Aweme();
        awemeObj.setUserId(userPhone);
        awemeObj.setAwemeType("2");
        awemeObj.setAuthorId(author.getUid());
        List<Aweme> awemesList = awemeMapper.selectAllByAuthorTypeAndUser(awemeObj);
        for (Aweme aweme : awemesList) {
            if (!awemes.contains(aweme)) {
                awemeMapper.deleteAweme(aweme);
            }
        }
    }


    /**
     * 单条更新
     */
    @Override
    public void update(Author author) {
        authorMapper.update(author);
    }

    @Override
    @Transactional
    public void delete(Author author) {
        authorMapper.delete(author);
        Aweme aweme = new Aweme();
        aweme.setUserId(author.getUserId());
        aweme.setAuthorId(author.getUid());
        awemeMapper.deleteAwemeByAuthor(aweme);

    }


    /**
     * 条件查询
     */
    @Override
    public List<Author> findBy(Author author) {
        return authorMapper.findBy(author);
    }
}
