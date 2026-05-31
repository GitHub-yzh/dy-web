package com.dy.yzh.controller;

import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Result;
import com.dy.yzh.service.AwemeService;
import com.dy.yzh.utils.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author chenzw
 * @date 2024-01-06
 */
@RestController
@RequestMapping(value = "/awemes")
public class AwemeController {

    @Autowired
    private AwemeService awemeService;

    @RequestMapping("/selectAll")
    public List<Aweme> selectAll(){
        return awemeService.selectAll();
    }

    @PostMapping("/selectAwemeId")
    public Result<String> selectAwemeId(@RequestBody String url){
        return Result.success(awemeService.selectAwemeId(url));
    }

    @PostMapping("/selectAwemeByUserId")
    public Result<List<Aweme>> selectByUserId(@RequestHeader("token")String token){
        try{
            String name = JWTUtil.getTokenInfo(token).get("name").asString();
            List<Aweme> awemes = awemeService.selectByUserId(name);
            return Result.success(awemes);
        }catch (Exception e){
            return Result.error(400,"查询视频失败");
        }
    }

    @PostMapping("/addAweme")
    public Result<Result> addAweme(@RequestBody Aweme aweme,@RequestHeader("token")String token){
        try{
            awemeService.addAweme(aweme,token);
            return Result.success();
        }catch (Exception e){
            return Result.error(400,e.getMessage());
        }
    }

    @PostMapping("/deleteAweme")
    public Result<Result> deleteAweme(@RequestBody Aweme aweme,@RequestHeader("token")String token){
        try{
            // 获取用户信息
            String userPhone = JWTUtil.getTokenInfo(token).get("name").asString();
            aweme.setUserId(userPhone);
            awemeService.deleteAweme(aweme);
            return Result.success();
        }catch (Exception e){
            return Result.error(400,"删除视频失败");
        }
    }

    @PostMapping("/allIsDeleteAweme")
    public Result<Result> allIsDeleteAweme(@RequestBody Aweme aweme,@RequestHeader("token")String token){
        try{
            // 获取用户信息
            String userPhone = JWTUtil.getTokenInfo(token).get("name").asString();
            aweme.setUserId(userPhone);
            awemeService.allIsDeleteAweme(aweme);
            return Result.success();
        }catch (Exception e){
            return Result.error(400,"删除视频失败");
        }
    }


}
