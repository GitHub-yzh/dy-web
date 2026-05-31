package com.dy.yzh.service.impl;

import com.dy.yzh.domain.Awemeks;
import com.dy.yzh.domain.User;
import com.dy.yzh.mapper.AwemeksMapper;
import com.dy.yzh.service.AwemeksService;
import com.dy.yzh.service.UserService;
import com.dy.yzh.utils.JWTUtil;
import com.dy.yzh.utils.KsUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class AwemeksServiceImpl implements AwemeksService {

    @Autowired
    private AwemeksMapper awemeksMapper;

    @Autowired
    UserService userService;


    /**
     * 单条添加
     */
    @Override
    public void add(Awemeks awemeks,String token) {
        try{
            // 获取用户信息
            String userPhone = JWTUtil.getTokenInfo(token).get("name").asString();
            User user = userService.selectUserByuserPhone(userPhone);
            if ("1".equals(user.getXhsStatus())) {
                throw new RuntimeException("联系管理，开启快手功能！");
            }

            List<Awemeks> awemeksArray = findBy(new Awemeks());
            Integer integer = Integer.valueOf(user.getVideoSum());
            if (awemeksArray.size()>=integer){
                throw new RuntimeException("监控视频数量限制");
            }

            String awemeUrl = awemeks.getAwemeUrl();
            String urlSub = awemeUrl.substring(0, 30);
            awemeks.setAwemeUrl(urlSub);
            String url = KsUtil.toUrl(urlSub);
            String str = url.split("\\?")[0];
            String[] split = str.split("/");
            String awemeId = split[split.length - 1];
            Awemeks awemeks1 = new Awemeks();
            awemeks1.setAwemeId(awemeId);
            List<Awemeks> by = awemeksMapper.findBy(awemeks1);
            if (by.size()>0){
                throw new RuntimeException("视频已经监控过了！");
            }
            awemeks.setId(String.valueOf(UUID.randomUUID()).replaceAll("-",""));
            awemeks.setUserId(userPhone);
            awemeks.setAwemeId(awemeId);
            awemeksMapper.insert(awemeks);
        }catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void delete(Awemeks awemeks) {
        awemeksMapper.delete(awemeks);
    }

    /**
     * 批量添加
     */
    @Override
    public void addBatch(List<Awemeks> awemekss) {
        if (awemekss.isEmpty()) {
            return;
        }
        awemeksMapper.insertBatch(awemekss);
    }

    /**
     * 单条更新
     */
    @Override
    public void update(Awemeks awemeks) {
        awemeksMapper.update(awemeks);
    }

    /**
     * 批量更新
     */
    @Override
    public void updateBatch(List<Awemeks> awemekss) {
        if (awemekss.isEmpty()) {
            return;
        }
        awemeksMapper.updateBatch(awemekss);
    }

    /**
     * 条件查询
     */
    @Override
    public List<Awemeks> findBy(Awemeks awemeks) {
        return awemeksMapper.findBy(awemeks);
    }
}
