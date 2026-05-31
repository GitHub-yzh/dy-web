package com.dy.yzh.mapper;

import com.dy.yzh.domain.UserLog;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserLogMapper {
    boolean insert(UserLog userLog);
}
