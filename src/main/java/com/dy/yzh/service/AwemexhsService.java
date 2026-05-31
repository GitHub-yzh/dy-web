package com.dy.yzh.service;

import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Awemexhs;

import java.util.List;

/**
 * @author chenzw
 * @date 2024-01-06
 */
public interface AwemexhsService {

    /**
     * 添加单条数据
     */
    void add(Awemexhs awemexhs);


    List<Awemexhs> selectAll();

    List<Awemexhs> selectAllByStatus();

    /**
     * 根据用户查询对应视频
     * @return
     */
    List<Awemexhs> selectByUserId(String userId);

    /**
     * add视频
     * @return
     */
    boolean addAwemexhs(String awemeUrl,String token);

    boolean deleteAwemexhs(Awemexhs awemexhs);

    /**
     * 修改视频状态
     * @param awemeId
     * @return
     */
    boolean updateAwemexhsStatus(String awemeId);
}

