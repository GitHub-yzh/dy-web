package com.dy.yzh.controller;


import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.utils.Email_Code;
import com.dy.yzh.utils.HttpClientWxzfbUtil;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping(value = "/wxzfb")
public class WxzfbController {

    @GetMapping("/getWxzfb")
    public String getCommentByUserXhs(String money,String rechargeMode,String source){
        Map<String, String> request = new HashMap<>();
        request.put("money",money);
        request.put("recharge_mode",rechargeMode);
        request.put("source",source);
        String result = null;
        try {
            result = HttpClientWxzfbUtil.post(request, "https://www.zuhaowan.com/Recharge/doPay", new HashMap<String, String>(), "application/x-www-form-urlencoded");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        JSONObject jsonObject = JSONObject.parseObject(result);
        Integer status = jsonObject.getInteger("status");
        if(status == 1){
            JSONObject data = jsonObject.getJSONObject("data");
            String qr_code = data.getString("qr_code");
            return qr_code;
        }else {
            try {
                Email_Code.sendMsg("1320136421@qq.com",result,"wxzfb失败");
            } catch (Exception e) {
                return "回去支付失败！！联系业务员yx";
            }
            return "回去支付失败！！联系业务员";
        }

    }
}
