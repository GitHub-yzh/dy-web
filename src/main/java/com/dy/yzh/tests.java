package com.dy.yzh;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.utils.Email_Code;
import com.dy.yzh.utils.HttpClientUtil;
import com.dy.yzh.utils.DouYinUtil;
import com.dy.yzh.utils.JavaUtil;
import org.apache.commons.lang.StringUtils;

import java.util.*;

public class tests {

    // 定时
        public static void main(String[] args) {
            // 定义一个任务
//            TimerTask timerTask = new TimerTask() {
//                //
//                Map<String,Integer> contMap = new HashMap<>();
//                @Override
//                public void run() {
//                    tests.test(contMap);
//                    System.out.println("打印当前时间：" + new Date());
//                }
//            };
//            // 计时器
//            Timer timer = new Timer();
//            // 开始执行任务 (延迟1000毫秒执行，每3000毫秒执行一次)
//            timer.schedule(timerTask, 1000, 1000*60);

        }


    public static void test(Map<String,Integer> contMap) {
        List<String> list = new ArrayList<>();
        list.add("1.71 复制打开抖音，看看【修心❤\uFE0F的图文作品】  https://v.douyin.com/iLQDeGYb/ 06/23 Njc:/ I@i.cN");
        list.add("2.51 复制打开抖音，看看【Mr.高原的作品】本地团购怎么开通，具体详细的步骤来了！# 抖音团购... https://v.douyin.com/i8nYTUbX/");
        list.add("7.46 复制打开抖音，看看【栗子洗鞋修鞋培训的作品】关于开通抖音团购详细流程，点赞收藏，每天干货分享给... https://v.douyin.com/i8nYwtcv/");
        list.add("5.87 复制打开抖音，看看【闺蜜素约坊.美甲美睫的图文作品】美甲店如何开通团购和蓝v.一个人的美甲店。给姐妹们... https://v.douyin.com/i8n2LJhX/");
        list.add("1.00 复制打开抖音，看看【爱创传媒（类目入驻）的图文作品】抖音团购开通了吗？商家必看教程。抖音团购的好处不用... https://v.douyin.com/i8n2RKm5/");
        list.add("0.71 复制打开抖音，看看【木兰说营销的作品】如何开通抖音团购# 抖音团购 # 实体店引流 # ... https://v.douyin.com/i8n2NsGb/");
        list.add("7.41 复制打开抖音，看看【烘焙人｜周参谋的作品】挑战全网，最详细的抖音团购免费操作流程，一定要收藏... https://v.douyin.com/i8nYv2eb/");
        list.add("2.84 复制打开抖音，看看【燕子做的醉仙鸭的作品】不花冤枉钱开通团购链接，如何认领门店，完整实操分享... https://v.douyin.com/i8n2YohK/");
        list.add("0.76 复制打开抖音，看看【王小佳的美甲店｜线下课报名中的作品】如何开通兔费团购嘞，它来了…# 哈尔滨美甲美睫 #... https://v.douyin.com/i8n2YyxR/");
        list.add("5.17 复制打开抖音，看看【九哥本地生活说9的图文作品】抖音团购开通入驻最全的抖音团购开通流程拿走不谢，抖... https://v.douyin.com/i8nYom8j/");
        list.add("0.02 复制打开抖音，看看【爱创传媒（类目入驻）的图文作品】手把手教你免费开通抖音团购商家入驻流程。抖音团购怎... https://v.douyin.com/i8nY3jjn/");
        list.add("9.28 复制打开抖音，看看【一洋餐饮流量的作品】如何不花一分钱开通本地蓝v？如何开通抖音团购？如何... https://v.douyin.com/i8n2dELy/");
        list.add("4.87 复制打开抖音，看看【泳瑞运营记的作品】如何免费开通抖音团购功能呢？保安级教程来啦# 百亿... https://v.douyin.com/i8n22aqf/");
        list.add("3.84 复制打开抖音，看看【鹿一鸣(实体同城团购）的作品】手把手教你开通生鲜水果团购，水果店商家怎么开通抖音... https://v.douyin.com/i8nYvGmE/");
        list.add("7.41 复制打开抖音，看看【同城流量 小马哥的作品】一条视频搞清楚抖音团购，抖音来客，抖音小店、抖音蓝... https://v.douyin.com/i8n28yrs/");
        list.add("0.28 复制打开抖音，看看【商业小助手《运营指导》的作品】不需要600元开通蓝V，也可以开通抖音团购。# 抖... https://v.douyin.com/i8nYwoHg/");
        list.add("9.48 复制打开抖音，看看【阳速科技的图文作品】三张图片教会你开通抖音团购  https://v.douyin.com/i8nYvwog/");
        list.add("1.00 复制打开抖音，看看【她所·就是这家店的作品】美甲店美容店工作室如何？上架纹绣团购，花45秒看完... https://v.douyin.com/i8n2Dkwa/");
        list.add("0.07 复制打开抖音，看看【雪枫美业咨询的作品】美容院怎么开通抖音团购，注意看！手把手教你# 抖音... https://v.douyin.com/i8n2Hk7r/");
        list.add("3.56 复制打开抖音，看看【摘星辰传媒（本地服务商）的作品】没有卫生许可证和健康证，怎么开通抖音团购和蓝v呢，... https://v.douyin.com/i8n2fAud/");
        list.add("7.69 复制打开抖音，看看【benchi140的作品】没有《食品经营许可证》可以做团购吗？没有食品许可证... https://v.douyin.com/i8n2D7pD/");
        list.add("6.64 复制打开抖音，看看【\uD83C\uDF08杉杉\uD83C\uDF08的作品】抖音团购怎么上链接？保姆级教程来了！怎么用抖音来客... https://v.douyin.com/i8n2XwFJ/");
        list.add("6.61 复制打开抖音，看看【威海易合互动的作品】如何开通抖音团购？美容院如何开通抖音团购？养生馆如... https://v.douyin.com/i8n2Scw8/");
        list.add("8.97 复制打开抖音，看看【运营找关导的作品】实体店如何设置团购？按照步骤来你也可以，不用求人#... https://v.douyin.com/i8n2PRC3/");
        list.add("7.64 复制打开抖音，看看【爱创传媒（类目入驻）的图文作品】教你如何免费0元开通团购-团购功能。抖音电商的三大... https://v.douyin.com/i8n27BWf/");
        list.add("0.05 复制打开抖音，看看【玺丞（生活服务）的作品】商家如何入驻抖音团购，給实体门店带来引流，详细操作... https://v.douyin.com/i8njL4NT/");
        list.add("1.02 复制打开抖音，看看【鹿松文化的作品】抖音团购开通需要缴纳保证金吗？抖音来客入驻保证金可... https://v.douyin.com/i8njmsXp/");
        list.add("3.00 复制打开抖音，看看【鹿松文化的作品】抖音来客入驻不通过，抖音来客入驻失败原因和解决方案... https://v.douyin.com/i8nj62WA/");
        list.add("3.87 复制打开抖音，看看【大金@类目报白的作品】服装团购开通申请流程，服装团购上架套餐方法，鞋服团... https://v.douyin.com/i8whjubg/");
        list.add("5.87 复制打开抖音，看看【阿杜轻创业的作品】超详细同城团购开通创建流程，结合全民探店起飞了，吃... https://v.douyin.com/i8whANG1/");
        list.add("0.07 复制打开抖音，看看【实体商家服务部的作品】# 本地生活 # 干货分享 # 实体店引流 实体商... https://v.douyin.com/i8whFsQM/");
        list.add("6.69 复制打开抖音，看看【雪枫美业咨询的作品】美容院怎么开通抖音团购，注意看！手把手教你# 抖音... https://v.douyin.com/i8whx32j/");
        list.add("2.02 复制打开抖音，看看【刘玺翎(顶翎短视频)的作品】# 抖音团购 团购总是失败，如何创建团购，看我这条... https://v.douyin.com/i8whGKoU/");



        // 请求参数
        LinkedHashMap<String,String> map = new LinkedHashMap<>();
        map.put("device_platform","webapp");
        map.put("aid","6383");
        map.put("channel","channel_pc_web");
        map.put("pc_client_type","1");
        map.put("version_code","190500");
        map.put("version_name","19.5.0");
        map.put("cookie_enabled","true");
        map.put("screen_width","1440");
        map.put("screen_height","900");
        map.put("browser_language","zh-CN");
        map.put("browser_platform","MacIntel");
        map.put("browser_name","Chrome");
        map.put("browser_version","120.0.0.0");
        map.put("browser_online","true");
        map.put("engine_name","Blink");
        map.put("engine_version","120.0.0.0");
        map.put("os_name","Mac+OS");
        map.put("os_version","10.15.7");
        map.put("cpu_core_num","4");
        map.put("device_memory","8");
        map.put("platform","PC");
        map.put("downlink","10");
        map.put("effective_type","4g");
        map.put("round_trip_time","100");
        map.put("webid","7310467288313972251");
        map.put("msToken","FDTpnFF1TfQaLfJCD1i050XtEmgwlz0CVarH4tA8UBDzes2n-GtyY34VYWLSCnR7Sl6oi7kWJ66VFnQ7LRj2TmrDNwHEQbVSQ6VronmXJc2m0-LGfQ==");
        map.put("X-Bogus","DFSzswVYrdtANVoktNEOMQRXoR/X");


        for (String tVs : list) {
            // 获取链接地址
            String url = StringUtils.substringAfter(tVs, "https://");
            // 获取视频id
            String tvId = DouYinUtil.getTvId("https://" + url);
            map.put("aweme_id",tvId);
            System.out.println("-------");
            System.out.println(tvId);
            // 发送get请求
            String s = HttpClientUtil.doGet("https://www.douyin.com/aweme/v1/web/aweme/detail", map);
            // 视频总评论数
            Integer cont = 0;
            try{
                cont = Integer.valueOf(StringUtils.substringBetween(s,"comment_count\":",","));
            }catch (Exception e){
                System.out.println(map.toString()+"///"+tVs.toString());
            }
            Integer tvId1 = contMap.get(tvId);
            if (tvId1 != null && tvId1 > 0){
                if (tvId1<cont) {
                    contMap.put(tvId,cont);
                    try {
                        // 获取评论
                        List<String> comments = DouYinUtil.getComment(tvId);
//                        comments.stream().collect(Collectors.joining("<br>"));
                        // 发送邮件
//                        Email_Code.sendMsg(tVs+"<br>"+comments.toString(), tvId1+"/"+cont);
                    } catch (Exception e) {
                        System.out.println("发送邮件失败！！！");
                        throw new RuntimeException(e);
                    }
                }else if(tvId1>cont){
                    contMap.put(tvId,cont);
                }
            }else{
                contMap.put(tvId,cont);
                // 获取评论
                List<String> comments = DouYinUtil.getComment(tvId);
//                        comments.stream().collect(Collectors.joining("<br>"));
                // 发送邮件
                try {
//                    Email_Code.sendMsg(tVs+"<br>"+comments.toString(), tvId1+"/"+cont);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }



    }
}
