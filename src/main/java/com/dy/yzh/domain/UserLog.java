package com.dy.yzh.domain;

import lombok.Data;

@Data

public class UserLog {

    private static final long serialVersionUID = 1L;


    private Integer id;

    private String userPhone;

    private String logType;

    private String createTime;
}
