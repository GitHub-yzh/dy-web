package com.dy.yzh.domain;

import lombok.Data;
import java.io.Serializable;

/**
 *
 * @author chenzw
 * @date 2024-04-06
 */
@Data
public class Author implements Serializable {

    private static final long serialVersionUID = 1L;


    private String id;

    /**
     * 作者名称
     */
    private String nickname;

    /**
     * 抖音用户id
     */
    private String uid;

    /**
     * 头像
     */
    private String heads;

    /**
     * 关注数量
     */
    private String followingCount;

    /**
     * 粉丝数量
     */
    private String followerCount;

    /**
     * 作品数量
     */
    private String awemeCount;

    /**
     * 获赞
     */
    private String totalFavorited;
    private String userId;
    private String secId;


}


