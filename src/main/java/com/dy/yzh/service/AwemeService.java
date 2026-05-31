package com.dy.yzh.service;

import com.dy.yzh.domain.Aweme;

import java.util.List;

/**
 * @author chenzw
 * @date 2024-01-06
 */
public interface AwemeService {

    /**
     * 添加单条数据
     */
    void add(Aweme aweme);


    List<Aweme> selectAll();
    String selectAwemeId(String url);

    List<Aweme> selectAllByStatus();

    /**
     * 根据用户查询对应视频
     * @return
     */
    List<Aweme> selectByUserId(String userId);
    List<Aweme> selectByUserId1(String userId);

    /**
     * add视频
     * @return
     */
    boolean addAweme(Aweme aweme,String token);

    boolean deleteAweme(Aweme aweme);
    boolean allIsDeleteAweme(Aweme aweme);

    /**
     * 修改视频状态
     * @param awemeId
     * @return
     */
    boolean updateAwemeStatus(String awemeId);
}

