package com.dy.yzh.utils;

import java.text.SimpleDateFormat;

public class JavaUtil {
    public static void main(String[] args) {

    }

    /**
     * 时间戳转日期
     * @param s 时间戳
     * @return
     */
    public static String timeToDate(Integer s){
        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//将时间转换指定格式的日期
        String date=f.format(Long.valueOf(s)*1000L);
        return date;
    }

    public static String timeHmToDate(Integer s){
        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//将时间转换指定格式的日期
        String date=f.format(Long.valueOf(s));
        return date;
    }
}
