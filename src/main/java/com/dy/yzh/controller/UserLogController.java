package com.dy.yzh.controller;

import com.dy.yzh.domain.Result;
import com.dy.yzh.domain.User;
import com.dy.yzh.domain.UserLog;
import com.dy.yzh.service.UserLogService;
import com.dy.yzh.utils.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/userLog")
public class UserLogController {

    @Autowired
    UserLogService userLogService;
    @GetMapping("/insert")
    public Result<List<User>> insert(@RequestHeader("token")String token){
        // 获取用户信息
        try{
            String userPhone = JWTUtil.getTokenInfo(token).get("name").asString();
            UserLog userLog = new UserLog();
            userLog.setLogType("1");
            userLog.setUserPhone(userPhone);
            userLogService.insert(userLog);
            return Result.success();

        }catch (Exception e){
            return Result.error(400,"添加用户操作行为失败，添加异常");
        }

    }
}
