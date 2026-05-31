package com.dy.yzh.domain;

import lombok.Data;

import java.io.Serializable;

@Data
public class Usercookie implements Serializable {

    private static final long serialVersionUID = 1L;


    private String id;

    /**
     * 用户手机号
     */
    private String userId;

    /**
     * cookie
     */
    private String cookie;

    /**
     * 1:dy2:xhshu3:ks
     */
    private String type;

    /**
     * 状态：0失效1ok
     */
    private String status;


}
