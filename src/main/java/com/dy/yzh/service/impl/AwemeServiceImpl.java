package com.dy.yzh.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.auth0.jwt.interfaces.Claim;
import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Comment;
import com.dy.yzh.domain.User;
import com.dy.yzh.mapper.AwemeMapper;
import com.dy.yzh.service.AwemeService;
import com.dy.yzh.service.CommentService;
import com.dy.yzh.service.UserService;
import com.dy.yzh.utils.DouYinUtil;
import com.dy.yzh.utils.HttpClientUtil;
import com.dy.yzh.utils.JWTUtil;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * @author chenzw
 * @date 2024-01-06
 */
@Service
public class AwemeServiceImpl implements AwemeService {


    @Autowired
    private AwemeMapper awemeMapper;

    @Autowired
    private UserService userService;

    @Autowired
    private CommentService commentService;


    /**
     * 单条添加
     */
    @Override
    public void add(Aweme aweme) {
        awemeMapper.insert(aweme);
    }

    @Override
    public List<Aweme> selectAll() {
        return awemeMapper.selectAll();
    }

    @Override
    public String selectAwemeId(String url) {
        String url1 = StringUtils.substringAfter(url, "https://");
        String urlTwo = StringUtils.substringBefore(url1, "/");
        url1 = "https://" + urlTwo + "/" + StringUtils.substringBefore(StringUtils.substringAfter(url1, "/"), "/") + "/";

        return DouYinUtil.getTvId(url1);
    }

    @Override
    public List<Aweme> selectAllByStatus() {
        return awemeMapper.selectAllByStatus();
    }

    @Override
    public List<Aweme> selectByUserId(String userId) {
        List<Aweme> awemes = awemeMapper.selectByUserId(userId);
//        Comment comment = new Comment();
//        comment.setUserId(userId);
//        for (Aweme aweme : awemes) {
//            comment.setAwemeId(aweme.getAwemeId());
//            String sum = commentService.sumComment(comment);
//            aweme.setSum(sum);
//        }
        return awemes;
    }
    @Override
    public List<Aweme> selectByUserId1(String userId) {
        return awemeMapper.selectByUserId1(userId);
    }

    @Override
    public boolean addAweme(Aweme aweme,String token) {
        try {
            // 获取用户信息
            String phone = JWTUtil.getTokenInfo(token).get("name").asString();
            List<Aweme> awemes = selectByUserId(phone);
            User user = userService.selectUserByuserPhone(phone);
            Integer integer = Integer.valueOf(user.getVideoSum());
            if (awemes.size()>=integer){
                throw new RuntimeException("监控视频数量限制");
            }
            String url = StringUtils.substringAfter(aweme.getAwemeUrl(), "https://");
            String urlTwo = StringUtils.substringBefore(url, "/");
            url = "https://" + urlTwo + "/" + StringUtils.substringBefore(StringUtils.substringAfter(url, "/"), "/") + "/";
            // 获取视频id
            String tvId = DouYinUtil.getTvId(url);
            if ("".equals(tvId)) {
                throw new RuntimeException("视频链接错误！");
            }
            // 视频是否已经添加
            List<User> users = userService.selectUserRoot(user.getUserRoot());
            for (User use : users) {
                Aweme awemeSelect = new Aweme();
                awemeSelect.setUserId(use.getUserPhone());
                awemeSelect.setAwemeId(tvId);
                Aweme aweme1 = awemeMapper.selectAwemeByUserAndAwemeId(awemeSelect);
                if (aweme1 != null) {
                    throw new RuntimeException("视频已经添加过了！");
                }
            }


//            Aweme aweme = new Aweme();
            aweme.setAwemeId(tvId);
            aweme.setAwemeUrl(url);
            aweme.setUserId(phone);
            try{
//                String s = HttpClientUtil.doGet("http://111.230.7.103:8080/getAwemeInfo?modalId=" + tvId);
//                String[] split = s.split("////");

                //不要的
//                JSONObject awemeInfo = DouYinUtil.getAwemeInfo(tvId);
//                String nickname = awemeInfo.getString("nickname");
//                if (nickname==null || nickname==""){
//                    throw new RuntimeException("视频异常了null！");
//                }


//                if(split[0] == null || split[0].equals("null")||split[0].equals("")){
//                    String sss = HttpClientUtil.doGet("http://111.230.7.103:8080/getAwemeInfo?modalId=" + tvId);
//                    split = sss.split("////");
//                    if(split[0] == null || split[0].equals("null")||split[0].equals("")){
//                        throw  new RuntimeException("windows");
//                    }
//                }
//                aweme.setAuthorId(split[0]);
//                aweme.setAwemeName(split[1]);
                aweme.setAuthorId("");
                aweme.setAwemeName("");
                try{
                    aweme.setAwemeTitle("");
                }catch (Exception e){
                    aweme.setAwemeTitle("");
                }

            }catch (Exception e){
                throw new RuntimeException("视频异常了吗！"+e.getMessage());
            }

            aweme.setId(String.valueOf(UUID.randomUUID()).replaceAll("-",""));
            return awemeMapper.addAweme(aweme);
        }catch (Exception e){
            if (e.getMessage() == null) {
                throw new RuntimeException("添加失败");
            }
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public boolean deleteAweme(Aweme aweme) {

        return awemeMapper.deleteAweme(aweme);
    }
    @Override
    public boolean allIsDeleteAweme(Aweme aweme) {
        // 查询最新评论在不在范围内，不在再删除
        String userId = aweme.getUserId();
        List<Aweme> awemes = awemeMapper.selectByUserId(userId);
        int ttii = 10;
        if(awemes.size()>10){
            ttii = 10;
        }else {
            ttii = awemes.size();
        }
        List<List<Aweme>> listsList = averageAssign(awemes, ttii);


        for (int i = 0; i < ttii; i++) {
            int okk = i;
            Thread t = new Thread(() -> {
                List<Aweme> awemes11 = listsList.get(okk);
                for (Aweme aweme1 : awemes11) {
                    try {
                        List<Comment> newComment = DouYinUtil.getNewComment(aweme1, userId);
                        if (newComment.get(0).getCreateTime().compareTo(aweme.getAwemeTitle())<0) {
                            awemeMapper.deleteAweme(aweme1);
                        }
                    } catch (Exception e) {
                        awemeMapper.deleteAweme(aweme1);
                    }
                }
            });
            t.start();
        }



        return true;
    }

    @Override
    public boolean updateAwemeStatus(String awemeId) {

        return awemeMapper.updateAwemeStatus(awemeId);
    }

    /**
     * 将一个List等分成n个list
     * @param source
     * @param n
     * @param <T>
     * @return
     */
    public static <T> List<List<T>> averageAssign(List<T> source, int n) {
        List<List<T>> result = new ArrayList<>();
        //(先计算出余数)
        int remainder = source.size() % n;
        //然后是商
        int number = source.size() / n;
        //偏移量
        int offset = 0;
        for (int i = 0; i < n; i++) {
            List<T> value;
            if (remainder > 0) {
                value = source.subList(i * number + offset, (i + 1) * number + offset + 1);
                remainder--;
                offset++;
            } else {
                value = source.subList(i * number + offset, (i + 1) * number + offset);
            }
            result.add(value);
        }
        return result;
    }
}
