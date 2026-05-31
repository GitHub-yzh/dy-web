package com.dy.yzh.domain;

import lombok.Data;

import java.io.Serializable;

@Data
public class Awemeks implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 视频id
     */
    private String awemeId;

    /**
     * 用户id
     */
    private String userId;

    /**
     * 视频url
     */
    private String awemeUrl;

    /**
     * 视频类型（1:视频监控手动添加,2:博主监控自动添加）
     */
    private String awemeType;

    /**
     * 视频名称
     */
    private String awemeName;

    /**
     * 视频文案
     */
    private String awemeTitle;

    /**
     * 视频状态（0:异常1:正常）
     */
    private Integer awemeStatus;

    private String id;

    private String authorId;


}
