package com.dy.yzh.service.impl;

import com.dy.yzh.domain.UserLog;
import com.dy.yzh.mapper.UserLogMapper;
import com.dy.yzh.service.UserLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserLogServiceImpl implements UserLogService {
    @Autowired
    UserLogMapper userLogMapper;
    @Override
    public boolean insert(UserLog userLog) {
        try{
            return userLogMapper.insert(userLog);
        }catch (Exception e){
            throw new RuntimeException("添加用户操作行为失败!!!");
        }
    }
}
