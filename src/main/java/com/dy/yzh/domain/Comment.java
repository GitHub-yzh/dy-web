package com.dy.yzh.domain;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class Comment implements Serializable {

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
     * 评论用户名称
     */
    private String shortId;

    /**
     * 用户评论时间
     */
    private String createTime;

    /**
     * 0未跟进1已跟进
     */
    private String status;
    private String secId;

    /**
     * 过滤评论
     */
    private List<String> texts;

    /**
     * 不包含评论
     */
    private List<String> delText;

    /**
     * 不包含名称
     */
    private List<String> delName;

    /**
     * 是否唯一 1唯一
     */
    private String sole;

    /**
     * 唯一判断开始时间
     */
    private String soleTime;
    private String ipLabel;
    private List<String> ipLabels;
    private String datathis;
    private String gender;



}
