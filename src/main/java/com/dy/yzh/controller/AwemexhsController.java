package com.dy.yzh.controller;

import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Awemexhs;
import com.dy.yzh.domain.Result;
import com.dy.yzh.service.AwemeService;
import com.dy.yzh.service.AwemexhsService;
import com.dy.yzh.utils.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author chenzw
 * @date 2024-01-06
 */
@RestController
@RequestMapping(value = "/awemesxhs")
public class AwemexhsController {

    @Autowired
    private AwemexhsService awemexhsService;

    @RequestMapping("/selectAll")
    public List<Awemexhs> selectAll(){
        return awemexhsService.selectAll();
    }

    @PostMapping("/selectAwemexhsByUserId")
    public Result<List<Awemexhs>> selectByUserId(@RequestHeader("token")String token){
        try{
            String name = JWTUtil.getTokenInfo(token).get("name").asString();
            List<Awemexhs> awemes = awemexhsService.selectByUserId(name);
            return Result.success(awemes);
        }catch (Exception e){
            return Result.error(400,"查询视频失败");
        }
    }

    @PostMapping("/addAwemexhs")
    public Result<Result> addAwemexhs(@RequestBody Awemexhs awemexhs, @RequestHeader("token")String token){
        try{
            awemexhsService.addAwemexhs(awemexhs.getAwemeUrl(),token);
            return Result.success();
        }catch (Exception e){
            return Result.error(400,e.getMessage());
        }
    }

    @PostMapping("/deleteAwemexhs")
    public Result<Result> deleteAwemexhs(@RequestBody Awemexhs awemexhs,@RequestHeader("token")String token){
        try{
            // 获取用户信息
            String userPhone = JWTUtil.getTokenInfo(token).get("name").asString();
            awemexhs.setUserId(userPhone);
            awemexhsService.deleteAwemexhs(awemexhs);
            return Result.success();
        }catch (Exception e){
            return Result.error(400,"删除视频失败");
        }
    }


}
