package com.dy.yzh.mapper;

import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Awemexhs;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author chenzw
 * @date 2024-01-06
 */
@Mapper
public interface AwemexhsMapper {


    void insert(@Param("awemexhs") Awemexhs awemexhs);

    List<Awemexhs> selectAll();

    List<Awemexhs> selectAllByStatus();

    List<Awemexhs> selectByUserId(String userId);

    Awemexhs selectAwemexhsByUserAndAwemexhsId(Awemexhs awemexhs);
    boolean deleteAwemexhs(Awemexhs awemexhs);

    boolean addAwemexhs(Awemexhs awemexhs);

    boolean updateAwemexhsStatus(String awemeId);
}

