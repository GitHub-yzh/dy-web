package com.dy.yzh.controller;


import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.domain.Result;
import com.dy.yzh.domain.User;
import com.dy.yzh.service.UserService;
import com.dy.yzh.utils.JWTUtil;
import com.dy.yzh.utils.SshUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/user")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User user){
        Map<String, Object> map = new HashMap<>();
        try{
            User login = userService.login(user);
            Map<String, String> payload = new HashMap<>();
            payload.put("name", login.getUserPhone());
            payload.put("password", login.getUserPwd());

            // 生成token
            String token = JWTUtil.getToken(payload);

            map.put("status", true);
            map.put("code", 200);
            map.put("msg", "登录成功");
            map.put("token", token); // 响应token，存储在客户端
        }catch (Exception e) {
            map.put("status", false);
            map.put("msg", "登录失败");
            map.put("code", "200");
        }
        return map;
    }

    @PostMapping("/addEmail")
    public Result updateUserEmail(@RequestBody User user,@RequestHeader("token")String token){
        // 获取用户信息
        try{
            String userPhone = JWTUtil.getTokenInfo(token).get("name").asString();
            user.setUserPhone(userPhone);
            userService.updateUserEmail(user);
            return Result.success();
        }catch (Exception e){
            return Result.error(400,e.getMessage());
        }

    }
    @PostMapping("/updateUser")
    public Result updateUser(@RequestBody User user){
        // 获取用户信息
        try{
            userService.update(user);
            return Result.success("修改成功");
        }catch (Exception e){
            return Result.error(400,"修改失败");
        }

    }

    @PostMapping("/selectUserByuserPhone")
    public Result selectUserByuserPhone(@RequestHeader("token")String token){
        // 获取用户信息
        try{
            String userPhone = JWTUtil.getTokenInfo(token).get("name").asString();
            User user = userService.selectUserByuserPhone(userPhone);
            return Result.success(user);
        }catch (Exception e){
            return Result.error(400,"用户信息获取失败");
        }

    }
    @PostMapping("/addUser")
    public Result addUser(@RequestHeader("token")String token,@RequestBody User user){
        // 获取用户信息
        try{
            String userPhone = JWTUtil.getTokenInfo(token).get("name").asString();
            User us = userService.selectUserByuserPhone(userPhone);
            user.setAuthorSun(us.getAuthorSun());
            User ifus = userService.selectUserByuserPhone(user.getUserPhone());
            if (ifus!=null) {
                return Result.error(400,"重复账号，请更换账号名");
            }
            List<User> users = userService.selectCreateUser(us.getAuthorSun());
            if (Integer.parseInt(us.getAuthorAwemesun()) <= users.size()) {
                return Result.error(400,"创建数量满了");
            }else{
                user.setUserMail("aaaa");
                userService.addUser(user);
                return Result.success("添加成功");
            }

        }catch (Exception e){
            return Result.error(400,"添加失败");
        }

    }

    @PostMapping("/selectCreateUser")
    public Result<List<User>> selectCreateUser(@RequestHeader("token")String token){
        // 获取用户信息
        try{
            String userPhone = JWTUtil.getTokenInfo(token).get("name").asString();
            User user = userService.selectUserByuserPhone(userPhone);
            List<User> users = userService.selectCreateUser(user.getAuthorSun());
            return Result.success(users);
        }catch (Exception e){
            return Result.error(400,"所创建用户信息获取失败");
        }

    }
    @PostMapping("/commandTo")
    public Result<String> commandTo(@RequestBody String serverId){
        // 获取用户信息
        try{
            serverId = JSONObject.parseObject(serverId).getString("serverId");
            String ip = serverId;
            if(serverId.equals("4")){
                ip = "47.121.183.162";
            }else if(serverId.equals("33")){
                ip = "47.122.129.228";
            }else if(serverId.equals("7")){
                ip = "8.155.1.48";
            }else if(serverId.equals("6")){
                ip = "47.120.56.100";
            }else if(serverId.equals("8")){
                ip = "47.121.199.166";
            }else if(serverId.equals("22")){
                ip = "8.130.65.118";
            }else if(serverId.equals("9")){
                ip = "8.138.34.7";
            }else if(serverId.equals("132")){
                ip = "8.134.70.94";
            }else if(serverId.equals("10")){
                ip = "101.200.141.140";
            }else if(serverId.equals("11")){
                ip = "110.40.205.122";
            }else if(serverId.equals("12")){
                ip = "49.235.101.197";
            }else if(serverId.equals("13")){
                ip = "47.120.32.255";
            }else if(serverId.equals("17")){
                ip = "8.130.169.93";
            }else if(serverId.equals("24")){
                ip = "47.109.129.248";
            }else if(serverId.equals("101")){
                ip = "47.116.87.106";
            }else if(serverId.equals("19")){
                ip = "8.138.45.132";
            }else if(serverId.equals("77")){
                ip = "47.110.245.85";
            }else if(serverId.equals("222")){
                ip = "47.120.4.67";
            }else if(serverId.equals("111")){
                ip = "47.115.215.68";
            }else if(serverId.equals("80")){
                ip = "47.109.192.13";
            }else if(serverId.equals("1000")){
                ip = "47.112.162.204";
            }else if(serverId.equals("666")){
                ip = "47.115.44.30";
            }else if(serverId.equals("23")){
                ip = "39.97.57.109";
            }else if(serverId.equals("123")){
                ip = "8.130.153.252";
            }else if(serverId.equals("34")){
                ip = "8.152.219.128";
            }else if(serverId.equals("32")){
                ip = "47.110.54.202";
            }else if(serverId.equals("31")){
                ip = "121.40.44.213";
            }else if(serverId.equals("30")){
                ip = "120.26.4.180";
            }else if(serverId.equals("41")){
                ip = "101.133.164.22";
            }
            SshUtil.commandTo(ip);
            return Result.success("成功重启服务器");
        }catch (Exception e){
            return Result.error(400,e.getMessage());
        }

    }
}
