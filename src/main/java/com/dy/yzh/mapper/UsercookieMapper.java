package com.dy.yzh.mapper;

import com.dy.yzh.domain.Usercookie;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UsercookieMapper {


    void insert(@Param("usercookie") Usercookie usercookie);


    void insertSelective(@Param("usercookie") Usercookie usercookie);


    /**
     * 批量插入
     * <p>提示: 调用时请进行校验，确保list不为空！</p>
     */
    void insertBatch(@Param("usercookies") List<Usercookie> usercookies);


    /**
     * 单条更新
     */
    void update(@Param("usercookie") Usercookie usercookie);


    /**
     * 批量更新
     */
    void updateBatch(@Param("usercookies") List<Usercookie> usercookies);


    /**
     * 批量合并（数据存在则更新，不存在则插入）
     */
    void mergeBatch(@Param("usercookies") List<Usercookie> usercookies);



    /**
     * 条件查询
     */
    List<Usercookie> findBy(@Param("usercookie") Usercookie usercookie);
}
