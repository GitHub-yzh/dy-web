package com.dy.yzh.mapper;


import com.dy.yzh.domain.Userscript;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * @author chenzw
 * @date 2025-06-20
 */
@Mapper
public interface UserscriptMapper {


    void insert(@Param("userscript") Userscript userscript);


    void insertSelective(@Param("userscript") Userscript userscript);


    /**
     * 批量插入
     * <p>提示: 调用时请进行校验，确保list不为空！</p>
     */
    void insertBatch(@Param("userscripts") List<Userscript> userscripts);


    /**
     * 单条更新
     */
    void update(@Param("userscript") Userscript userscript);


    /**
     * 批量更新
     */
    void updateBatch(@Param("userscripts") List<Userscript> userscripts);


    /**
     * 批量合并（数据存在则更新，不存在则插入）
     */
    void mergeBatch(@Param("userscripts") List<Userscript> userscripts);



    /**
     * 条件查询
     */
    List<Userscript> findBy(@Param("userscript") Userscript userscript);
}

