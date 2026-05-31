package com.dy.yzh.domain;

import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author chenzw
 * @date 2024-01-06
 */
@Data
public class Awemexhs implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 视频id
     */
    private String id;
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
     * 视频类型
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
     * 视频文案
     */
    private String awemeStatus;
    private String shareid;

    private String xsecToken;


}


