package com.dy.yzh.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.User;
import com.dy.yzh.mapper.AwemeMapper;
import com.dy.yzh.service.KeyService;
import com.dy.yzh.service.UserService;
import com.dy.yzh.utils.DouYinUtil;
import com.dy.yzh.utils.HttpClientUtil;
import com.dy.yzh.utils.JWTUtil;
import com.gargoylesoftware.htmlunit.WebClient;
import com.gargoylesoftware.htmlunit.html.Html;
import com.gargoylesoftware.htmlunit.html.HtmlPage;
import org.apache.commons.lang.StringUtils;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
public class KeyServiceImpl implements KeyService {

    @Autowired
    AwemeMapper awemeMapper;

    @Autowired
    UserService userService;

    @Override
    public String KeyAddAweme() {

        List<Aweme> awemes = awemeMapper.selectAll();
        for (Aweme aweme : awemes) {
            try{
                try {
                    // 动态页面的URL
                    String url = "https://www.douyin.com/discover?modal_id="+aweme.getAwemeId();

                    // 发送HTTP GET请求
                    Document doc = Jsoup.connect(url).get();

                    // 打印页面内容
                    String string = doc.toString();
                    String nickname =  StringUtils.substringBetween(string, "\\\"nickname\\\":\\\"", "\\\",");
                    String desc =  StringUtils.substringBetween(string, "\\\"desc\\\":\\\"", "\\\",");
                    String uid =  StringUtils.substringBetween(string, "\\\"uid\\\":\\\"", "\\\",");
                    System.out.println(uid+"////"+nickname+"////"+desc);
                    // 如果页面需要登录验证，可以添加cookie
                    // doc = Jsoup.connect(url)
                    //     .cookie("sessionId", "your_session_id_here")
                    //     .get();
//                    String[] split = s.split("////");
                    aweme.setAuthorId(uid);
                    aweme.setAwemeName(nickname);
                    aweme.setAwemeTitle(desc);
                    awemeMapper.update(aweme);
                } catch (Exception e) {
                    continue;
                }
//                String s = HttpClientUtil.doGet("http://111.230.7.103:8080/selectAwemeInfo?modalId=" + aweme.getAwemeId());

            }catch (Exception e){
                continue;
            }
        }

        return "yes";

    }
}
