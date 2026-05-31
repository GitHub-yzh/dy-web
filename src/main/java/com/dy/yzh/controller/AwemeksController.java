package com.dy.yzh.controller;

import com.dy.yzh.domain.Aweme;
import com.dy.yzh.domain.Awemeks;
import com.dy.yzh.domain.Result;
import com.dy.yzh.service.AwemeService;
import com.dy.yzh.service.AwemeksService;
import com.dy.yzh.utils.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author chenzw
 * @date 2024-01-06
 */
@RestController
@RequestMapping(value = "/awemeks")
public class AwemeksController {

    @Autowired
    private AwemeksService awemeksService;

    @PostMapping("/selectAwemeksByUserId")
    public Result<List<Awemeks>> selectByUserId(@RequestHeader("token")String token){
        try{
            String name = JWTUtil.getTokenInfo(token).get("name").asString();
            Awemeks awemeks =new Awemeks();
            awemeks.setUserId(name);
            List<Awemeks> awemekss = awemeksService.findBy(awemeks);
            return Result.success(awemekss);
        }catch (Exception e){
            return Result.error(400,"查询视频失败");
        }
    }

    @PostMapping("/addAwemeks")
    public Result<Result> addAweme(@RequestBody Awemeks awemeks,@RequestHeader("token")String token){
        try{
            awemeksService.add(awemeks,token);
            return Result.success();
        }catch (Exception e){
            return Result.error(400,e.getMessage());
        }
    }

    @PostMapping("/deleteAwemeks")
    public Result<Result> deleteAwemeks(@RequestBody Awemeks awemeks,@RequestHeader("token")String token){
        try{
            // 获取用户信息
            String userPhone = JWTUtil.getTokenInfo(token).get("name").asString();
            if (userPhone!=null && userPhone!="") {
                awemeks.setUserId(userPhone);
                awemeksService.delete(awemeks);
            }
            return Result.success();
        }catch (Exception e){
            return Result.error(400,"删除视频失败");
        }
    }


}
