package com.dy.yzh.domain;

import lombok.Data;

import java.io.Serializable;

@Data
public class Commentks implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 用户id
     */
    private String uid;

    /**
     * 用户id手机号
     */
    private String userId;

    /**
     * 视频id
     */
    private String awemeId;

    /**
     * 作者id
     */
    private String authorId;

    /**
     * 评论内容
     */
    private String text;

    /**
     * 评论用户名称
     */
    private String nickname;

    /**
     * 用户评论时间
     */
    private String createTime;

    /**
     * 0未跟进1已跟进
     */
    private String status;

    /**
     * 视频跳转id
     */
    private String secId;

    /**
     * 跳视频下评论id
     */
    private String shareid;


}
