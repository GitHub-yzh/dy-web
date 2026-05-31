package com.dy.yzh.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Awemexhs;
import com.dy.yzh.domain.User;
import com.dy.yzh.mapper.AwemeMapper;
import com.dy.yzh.mapper.AwemexhsMapper;
import com.dy.yzh.service.AwemeService;
import com.dy.yzh.service.AwemexhsService;
import com.dy.yzh.service.UserService;
import com.dy.yzh.utils.DouYinUtil;
import com.dy.yzh.utils.JWTUtil;
import com.dy.yzh.utils.XiaoHongUtil;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * @author chenzw
 * @date 2024-01-06
 */
@Service
public class AwemexhsServiceImpl implements AwemexhsService {


    @Autowired
    private AwemexhsMapper awemexhsMapper;

    @Autowired
    private UserService userService;


    /**
     * 单条添加
     */
    @Override
    public void add(Awemexhs awemexhs) {
        awemexhsMapper.insert(awemexhs);
    }

    @Override
    public List<Awemexhs> selectAll() {
        return awemexhsMapper.selectAll();
    }

    @Override
    public List<Awemexhs> selectAllByStatus() {
        return awemexhsMapper.selectAllByStatus();
    }

    @Override
    public List<Awemexhs> selectByUserId(String userId) {
        return awemexhsMapper.selectByUserId(userId);
    }

    @Override
    public boolean addAwemexhs(String awemeUrl,String token) {
        try {
            // 获取用户信息
            String phone = JWTUtil.getTokenInfo(token).get("name").asString();
            List<Awemexhs> awemes = selectByUserId(phone);
            User user = userService.selectUserByuserPhone(phone);
            if ("1".equals(user.getXhsStatus())||"132".equals(user.getXhsStatus())) {
                throw new RuntimeException("联系管理，开启小红书功能！");
            }
            Integer integer = Integer.valueOf(user.getUserWx());
            if (awemes.size()>=integer){
                throw new RuntimeException("监控视频数量限制");
            }
            String url = StringUtils.substringAfter(awemeUrl, "https://");
            String xsecToken = StringUtils.substringAfter(awemeUrl,"xsec_token=");
            xsecToken = StringUtils.substringBefore(xsecToken,"=")+"=";
            String urlTwo = StringUtils.substringBefore(url, "/");
            url = "http://" + StringUtils.substringBefore(url, "，");
            // 获取视频id
            String tvId = XiaoHongUtil.getXhsTvId(url);

            if ("".equals(tvId)) {
                throw new RuntimeException("视频链接错误！");
            }
            // 视频是否已经添加
            Awemexhs awemeSelect = new Awemexhs();
            awemeSelect.setXsecToken(xsecToken);
            awemeSelect.setUserId(phone);
            awemeSelect.setAwemeId(tvId);
            Awemexhs aweme1 = awemexhsMapper.selectAwemexhsByUserAndAwemexhsId(awemeSelect);
            if (aweme1 != null) {
                throw new RuntimeException("视频已经添加过了！");
            }

            Awemexhs aweme = new Awemexhs();
            aweme.setAwemeId(tvId);
            aweme.setXsecToken(xsecToken);
            aweme.setAwemeUrl(url);
            aweme.setUserId(phone);
//            String awemeInfo = XiaoHongUtil.getAwemeInfoXhs(tvId);
//            JSONObject jsonObject = JSONObject.parseObject(awemeInfo).getJSONObject("data").getJSONArray("items").getJSONObject(0).getJSONObject("note_card");
//            String nickname = jsonObject.getJSONObject("user").getString("nickname");
//            String previewTitle = jsonObject.getString("desc");
//            String title = jsonObject.getString("title");

//            if (nickname==null || "".equals(nickname)) {
//                throw new RuntimeException("视频异常了吗！");
//            }
//            aweme.setAwemeName(nickname);
//            if (title != "" && title != null){
//                aweme.setAwemeTitle(title);
//            }else {
//                aweme.setAwemeTitle(previewTitle);
//            }
            aweme.setId(String.valueOf(UUID.randomUUID()).replaceAll("-",""));
            return awemexhsMapper.addAwemexhs(aweme);
        }catch (Exception e){
            if (e.getMessage() == null) {
                throw new RuntimeException("添加失败,请联系管理员");
            }
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public boolean deleteAwemexhs(Awemexhs awemexhs) {

        return awemexhsMapper.deleteAwemexhs(awemexhs);
    }

    @Override
    public boolean updateAwemexhsStatus(String awemeId) {

        return awemexhsMapper.updateAwemexhsStatus(awemeId);
    }
}
