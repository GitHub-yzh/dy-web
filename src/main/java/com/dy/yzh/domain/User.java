package com.dy.yzh.domain;

import lombok.Data;

import java.io.Serializable;

/**
 *
 * @author chenzw
 * @date 2024-01-06
 */
@Data
public class User implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 用户id
     */
    private String userId;

    /**
     * 手机号
     */
    private String userPhone;

    /**
     * 密码
     */
    private String userPwd;

    /**
     * 邮箱
     */
    private String userMail;

    /**
     * 视频总数限制
     */
    private String videoSum;

    /**
     * 用户微信
     */
    private String userWx;

    /**
     * 业务员
     */
    private String salesmanId;

    private String xhsStatus;
    private String authorSun;
    private String authorAwemesun;
    private String userRoot;


}
