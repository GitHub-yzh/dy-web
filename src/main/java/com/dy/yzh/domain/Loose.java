package com.dy.yzh.domain;

import lombok.Data;

import java.io.Serializable;

@Data
public class Loose implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * id
     */
    private String id;

    /**
     * 排序
     */
    private Integer serial;

    /**
     * 二维码图片url
     */
    private String url;

    /**
     * 微信号
     */
    private String wx;

    /**
     * 客户名
     */
    private String name;

    /**
     * 访问数量
     */
    private Integer sum;


}
