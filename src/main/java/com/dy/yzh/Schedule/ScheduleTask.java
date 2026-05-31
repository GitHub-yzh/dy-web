package com.dy.yzh.Schedule;


import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dy.yzh.controller.CommentController;
import com.dy.yzh.domain.*;
import com.dy.yzh.service.*;
import com.dy.yzh.utils.*;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;


import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import javax.script.*;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;

//@Component注解用于对那些比较中立的类进行注释；
//相对与在持久层、业务层和控制层分别采用 @Repository、@Service 和 @Controller 对分层中的类进行注释
@Component
@EnableScheduling   // 1.开启定时任务
public class ScheduleTask {

    @Autowired
    AwemeService awemeService;

    @Autowired
    UsercookieService usercookieService;

    @Autowired
    AuthorService authorService;

    @Autowired
    SecService secService;

    @Autowired
    AwemexhsService awemexhsService;

    @Autowired
    UserService userService;

    @Autowired
    CommentService commentService;

    @Autowired
    AwemeksService awemeksService;

    @Autowired
    CommentxhsService commentxhsService;

    @Autowired
    CommentksService commentksService;

    public static ConcurrentMap<String,List<String>> concurrentMap = new ConcurrentHashMap<>();
    public static ConcurrentMap<String,String> concurrentMapRem = new ConcurrentHashMap<>();

    Map<String,Integer> contMap = new HashMap<>();
    Map<String,Integer> contMapKs = new HashMap<>();

    //记录异常次数
    Map<String,Integer> errMap = new HashMap<>();

    //存储最新评论
    public static Map<String,String> map = new HashMap<>();
    public static Map<String,String> mapKs = new HashMap<>();


    List<Object> list = new ArrayList<>();
//    @Scheduled(cron = "0/20 * * * * ?")

    // 测试
//    @Scheduled(fixedDelay = 20000)
//    public void test(){
//        SshUtil.
//    }
    public void getCommentTask(){
        String s = HttpClientUtil.doGet("http://47.119.20.222:8080/auto/getCommentByUser?userPhone=yzh5&ifText=&delText=&delName=&sole=1");
        List<Object> jsonArray = JSONObject.parseArray(s);
        if (list.size() == 0) {
            list = jsonArray;
        }else {
            int i = jsonArray.indexOf(list.get(0));
            list = jsonArray;
            if (i>0) {
                List<Object> objects = jsonArray.subList(0, i);
                for (Object object : objects) {
                    JSONObject object1 = JSONObject.parseObject(object.toString());
                    Object secId = object1.get("secId");
                    JSONObject json  = new JSONObject();
                    json.put("confer_industry_code",190421);
                    JSONArray jsonArray1 = new JSONArray();
                    JSONObject j = new JSONObject();
                    j.put("sec_uid",secId);
                    jsonArray1.add(j);
                    json.put("users",jsonArray1);
                    json.put("renewal_type",1);
                    json.put("expire_time",1748880000);
                    json.put("biz",2);
                    json.put("sender_type",1);
                    json.put("department_id",0);
                    json.put("job_id",26267206);
                    HttpClientAutoUtil.doPostOffer("https://e.douyin.com/aweme/v1/saiyan/perms/confer/offer",json.toJSONString());
                }

            }
        }


    }


//    @Scheduled(cron = "0 0 12 * * ?")  //明天凌晨三点
    public void task() {
        try {
            List<Aweme> awemes = awemeService.selectAll();
            List<String> list = new ArrayList<>();
            for (Aweme aweme : awemes) {
                list.add(aweme.getId());
            }
            for (String key : map.keySet()) {
                if (!awemes.contains(key)) {
                    map.remove(key);
                }
            }

            for (String key : errMap.keySet()) {
                Integer errInt = errMap.get(key);
                if (errInt > 3) {
                    awemeService.updateAwemeStatus(key);
                }
            }
            errMap = new HashMap<>();
        }catch (Exception e){
            System.out.println("定时问题!!!");
        }
    }


    /**
     * 抖音视频监控
     */
//    @Scheduled(fixedDelay = 10000)//在执行完后停留10秒再执行
//    @Scheduled(cron = "0/20 * * * * ?") //间隔10秒
    public void configureTasks() throws InterruptedException {
        int oii = 0;
        List<User> users = userService.selectUserAll();
        for (User userObj : users) {

            if("41".equals(userObj.getSalesmanId())) {

                oii++;
            }
        }
        CountDownLatch latch = new CountDownLatch(oii);
        try{
                for (User userObj : users) {

                    if("41".equals(userObj.getSalesmanId())) {

                        Thread t = new Thread(() -> {
                            try {
                                lll(userObj);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }finally {
                                latch.countDown();
                            }
                        });
                        t.start();
                    }

                }

        }catch (Exception e){
//            System.out.println(e.getMessage());
        }finally {
            latch.await();
        }



    }
//    @Scheduled(cron = "30 10 * * * ?")  //每小时的10分30秒触发任务
    public void configureTasksAuthor() {
        try{
            System.out.println("第一个定时任务开始 : " + LocalDateTime.now().toLocalTime() + "\r\n线程 : " + Thread.currentThread().getName());
            List<User> users = userService.selectUserAll();
            Thread t1 = new Thread(() -> {
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                for (User userObj : users) {
                    if("2".equals(userObj.getSalesmanId())) {
//                        Thread t = new Thread(() -> {
                            try {
                                authorTask(userObj);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
//                        });
//                        t.start();
                    }
                }
            });
            t1.start();
            try {
                t1.join();//注意这里
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
//
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


    }

    /**
     * 小红书
     */
//    @Scheduled(cron = "0/10 * * * * ?")  //间隔1秒
    public void configureTasksXhs() {
        try{
            List<User> users = userService.selectUserAll();
            List<User> us = new ArrayList<>();
            for (User user : users) {
                if("9".equals(user.getXhsStatus())) {
                    us.add(user);
                }

            }
            CountDownLatch latch = new CountDownLatch(us.size());

            for (User userObj : users) {
                if("9".equals(userObj.getXhsStatus())) {
                    Thread t = new Thread(() -> {
                        try {
                            lllXhs(userObj);
                            latch.countDown();
                        } catch (InterruptedException e) {
                            try {
                                latch.await();
                            } catch (InterruptedException ex) {
                                throw new RuntimeException(ex);
                            }
                            throw new RuntimeException(e);
                        }
                    });
                    t.start();
                }
            }
            latch.await();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


    }

    public void
    lll(User userObj) throws InterruptedException {


        String userId = userObj.getUserPhone();
        List<Aweme> awemes = awemeService.selectByUserId(userObj.getUserPhone());

        int ttii = 10;
        if(awemes.size()>70){
            ttii = 70;
        }else {
            ttii = awemes.size();
        }
        CountDownLatch latch = new CountDownLatch(ttii);
        try{

        for (int i = 0; i < ttii; i++) {

            List<List<Aweme>> listsList = averageAssign(awemes, ttii);
            int okk = i;
            Thread t = new Thread(() -> {
                try{
                List<Aweme> awemes1 = listsList.get(okk);
                for (Aweme aweme : awemes1) {
                    // 获取视频id
                    String tvId = aweme.getAwemeId();
                    String id = aweme.getId();
                    if (map.get(id+userId) == null) {
                        map.put(id+userId,"");
                    }

                    // 视频总评论数
                    Integer cont = 0;
                    try{
                        cont = DouYinUtil.getCont(aweme);
                    }catch (Exception e){
                        if (errMap.get(tvId) == null) {
                            errMap.put(tvId,1);
                        }else {
                            errMap.put(tvId,errMap.get(tvId)+1);
                        }
//                System.out.println("视频异常了！"+tvId);
                        continue;
                    }
                    Integer tvId1 = contMap.get(tvId+userId);
                    if (tvId1 != null && tvId1 > 0){
                        if (tvId1<cont) {
                            contMap.put(tvId+userId,cont);
                            try {
                                // 获取评论
                                List<Comment> comments = DouYinUtil.getComment2(aweme,userId);

                                if (comments != null) {
                                    User user = userService.selectUserByuserPhone(aweme.getUserId());

                                    if (user.getSalesmanId().equals("3")) {
                                        Comment comment = comments.get(0);
                                        String uid = comment.getUid();
                                        String awemeId = comment.getAwemeId();
                                        String nickname = comment.getNickname();
                                        String text = comment.getText();
                                        String createTime = comment.getCreateTime();

                                        Email_Code.sendMsg(user.getUserMail(), "跳转视频：<br>"+"http://47.119.20.222:9890/aweme.html?awemeId="+awemeId+"<br>评论时间："+createTime+"<br>跳转用户主页:<br>"+"http://47.119.20.222:9890/test.html?uid="+uid+"<br>抖音名："+nickname+"<br>内容："+text+"<br>", tvId1+"/"+cont);
                                    }
                            else if(user.getXhsStatus().equals("888")){
                                Comment comment = comments.get(0);
                                String uid = comment.getUid();
                                String awemeId = comment.getAwemeId();
                                String nickname = comment.getNickname();
                                String text = comment.getText();
                                String secId = comment.getSecId();
                                String createTime = comment.getCreateTime();
                                String[] split1 = userObj.getUserMail().split("aaaa");
                                boolean fffff = false;
                                if (split1.length>0){
                                    String[] split = split1[0].split("/");
                                    for (String s : split) {
                                        if(text.contains(s)){
                                            fffff = true;
                                        }
                                    }
                                }else {
                                    fffff = true;
                                }

                                boolean aaaa = false;
                                if (split1.length>1) {
                                    String[] split2 = split1[1].split("/");
                                    for (String s : split2) {
                                        if(nickname.contains(s)){
                                            aaaa = true;
                                        }
                                    }
                                }else {
                                    aaaa = false;
                                }
                                if (fffff&!aaaa){
                                    DindinMessageUtil.toMessage(user.getUserWx(),"用户名："+nickname+"\n评论内容："+text+"\n评论时间："+createTime+"\n主页链接："+"https://www.douyin.com/user/"+secId+"\n视频链接："+"https://v.douyin.com/"+aweme.getAwemeUrl());
                                }
                            }else{
                                        commentService.addBatch(comments);
                                    }
                            break;
//                                    else {


//                                System.out.println("监控到："+comments.get(0).toString());


//                                    }


                                }
                            } catch (Exception e) {
                                System.out.println("监控数据添加失败！！！");
                            }
                        }else if(tvId1>cont){
                            contMap.put(tvId+userId,cont);
                        }
                    }else{
                        contMap.put(tvId+userId,cont);
                        // 初始化
                        try {
                            DouYinUtil.getComment2(aweme,userId);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }catch (Exception e){
                    throw e;
            }finally {
                    latch.countDown();
                }

            });
            t.start();
        }
        }catch (Exception e){

            throw e;
        }finally {
            latch.await();
        }



//        for (Aweme aweme : awemes) {
//
//            // 获取视频id
//            String tvId = aweme.getAwemeId();
//            String id = aweme.getId();
//            if (map.get(id+userId) == null) {
//                map.put(id+userId,"");
//            }
//
//            // 视频总评论数
//            Integer cont = 0;
//            try{
//                cont = DouYinUtil.getCont(aweme);
//            }catch (Exception e){
//                if (errMap.get(tvId) == null) {
//                    errMap.put(tvId,1);
//                }else {
//                    errMap.put(tvId,errMap.get(tvId)+1);
//                }
////                System.out.println("视频异常了！"+tvId);
//                continue;
//            }
//            Integer tvId1 = contMap.get(tvId+userId);
//            if (tvId1 != null && tvId1 > 0){
//                if (tvId1<cont) {
//                    contMap.put(tvId+userId,cont);
//                    try {
//                        // 获取评论
//                        List<Comment> comments = DouYinUtil.getComment2(aweme,userId);
//
//                        if (comments != null) {
//                            User user = userService.selectUserByuserPhone(aweme.getUserId());
//
//                            if (user.getSalesmanId().equals("3")) {
//                                Comment comment = comments.get(0);
//                                String uid = comment.getUid();
//                                String awemeId = comment.getAwemeId();
//                                String nickname = comment.getNickname();
//                                String text = comment.getText();
//                                String createTime = comment.getCreateTime();
//
//                                Email_Code.sendMsg(user.getUserMail(), "跳转视频：<br>"+"http://47.119.20.222:9890/aweme.html?awemeId="+awemeId+"<br>评论时间："+createTime+"<br>跳转用户主页:<br>"+"http://47.119.20.222:9890/test.html?uid="+uid+"<br>抖音名："+nickname+"<br>内容："+text+"<br>", tvId1+"/"+cont);
//                            }
////                            else if(user.getXhsStatus().equals("132")){
////                                Comment comment = comments.get(0);
////                                String uid = comment.getUid();
////                                String awemeId = comment.getAwemeId();
////                                String nickname = comment.getNickname();
////                                String text = comment.getText();
////                                String secId = comment.getSecId();
////                                String createTime = comment.getCreateTime();
////
////                                DindinMessageUtil.toMessage(user.getUserWx(),"用户名："+nickname+"\n评论内容："+text+"\n评论时间："+createTime+"\n主页链接："+"https://www.douyin.com/user/"+secId+"\n视频链接："+"https://v.douyin.com/"+aweme.getAwemeUrl());
////                            }
//                            else {
//                                commentService.addBatch(comments);
//
////                                System.out.println("监控到："+comments.get(0).toString());
//
//
//                            }
//
//
//                        }
//                    } catch (Exception e) {
//                        System.out.println("监控数据添加失败！！！");
//                    }
//                }else if(tvId1>cont){
//                    contMap.put(tvId+userId,cont);
//                }
//            }else{
//                contMap.put(tvId+userId,cont);
//                // 初始化
//                DouYinUtil.getComment2(aweme,userId);
//
//                // 发送邮件
//                try {
////                    Email_Code.sendMsg(tVs+"<br>"+comments.toString(), tvId1+"/"+cont);
//                } catch (Exception e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        }
    }

    /**
     * 作者监控
     * @param userObj
     * @throws InterruptedException
     */
    public void authorTask(User userObj) throws InterruptedException {
        String userId = userObj.getUserId();
        Author authorObj = new Author();
        authorObj.setUserId(userObj.getUserPhone());

        List<Author> authors = authorService.findBy(authorObj);
        for (Author author : authors) {
            try{
                authorService.authorNewAwemeAdd(author,userObj);
            }catch (Exception e){
                System.out.println("监控作者异常！"+author.getUid());
            }

            // 作品数量
//            Integer authorNum = awemeList.getJSONObject(0).getJSONObject("author").getInteger("aweme_count");

        }
    }


    public int iii = 0;
    public void lllXhs(User userObj) throws InterruptedException {
        String userId = userObj.getUserPhone();
        List<Awemexhs> awemexhss = awemexhsService.selectByUserId(userObj.getUserPhone());
        for (Awemexhs awemexhs : awemexhss) {

            // 获取视频id
            String tvId = awemexhs.getAwemeId();
            String id = awemexhs.getId();
            if (map.get(id+userId) == null) {
                map.put(id+userId,"");
            }
            // 发送get请求
//            String s = DouYinUtil.getAwemeInfo(tvId);
            // 视频总评论数
            Integer cont = 0;
            try{
                XiaoHongUtil xiaoHongUtil = new XiaoHongUtil();
                Usercookie usercookie = new Usercookie();
                usercookie.setUserId(userId);
                usercookie.setType("2");
                usercookie.setStatus("1");
                List<Usercookie> usercookieList = usercookieService.findBy(usercookie);

                cont = xiaoHongUtil.getContXhs(awemexhs,userId,usercookieList,iii);
                System.out.println(iii+"评论数量"+cont);
                Thread.sleep(10000);
                iii++;

                if (iii>200) {
                    iii = 1;
                }


//                XiaoHongUtil.getCommentXhs(awemexhs,3,userId);
//                XiaoHongUtil.getCommentXhs(awemexhs,3,userId);
//                XiaoHongUtil.getCommentXhs(awemexhs,3,userId);




                // 停1秒

//                    cont = Integer.valueOf(StringUtils.substringBetween(s,"comment_count\":",","));
            }catch (Exception e){
                Thread.sleep(10000);
//                if (errMap.get(tvId) == null) {
//                    errMap.put(tvId,1);
//                }else {
//                    errMap.put(tvId,errMap.get(tvId)+1);
//                }
                System.out.println("视频异常了！"+tvId);
                continue;
            }
            Integer tvId1 = contMap.get(tvId+userId);
            if (tvId1 != null && tvId1 > 0){
                if (tvId1<cont) {
                    contMap.put(tvId+userId,cont);
                    try {
                        // 获取评论
                        List<Commentxhs> comments = XiaoHongUtil.getCommentXhs(awemexhs,4,userId);
                        // 发送邮件
                        // 获取收件邮箱
                        if (comments != null) {
//                            User user = userService.selectUserByuserPhone(awemexhs.getUserId());
//                            Email_Code.sendMsg(user.getUserMail(),"跳转视频：<br>"+"http://47.119.20.222:9890/awemexhs.html?awemeId="+awemexhs.getAwemeId()+"<br>"+comments.toString(), "小红书"+tvId1+"/"+cont);


                            System.out.println("101//"+comments.get(0).getNickname());
//                            commentxhsService.addBatch(comments);
                        }
                    } catch (Exception e) {
                        Thread.sleep(5000);
                        System.out.println("发送邮件失败！！！"+e.getMessage());
                    }
                }else if(tvId1>cont){
                    contMap.put(tvId+userId,cont);
                }
            }else{
                contMap.put(tvId+userId,cont);
                // 初始化
//                XiaoHongUtil.getCommentXhs(awemexhs,5,userId);
                // 获取评论
//                    List<String> comments = DouYinUtil.getComment2(aweme);
//                        comments.stream().collect(Collectors.joining("<br>"));

            }
        }
//            Thread.sleep(1000 * 5);
    }


    /**
     * 快手
     */
//    @Scheduled(cron = "0/20 * * * * ?")  //间隔1秒
    public void configureTasksKs() {
        try{
            List<User> users = userService.selectUserAll();
            CountDownLatch latch = new CountDownLatch(users.size());

                for (User userObj : users) {
                    Thread t = new Thread(() -> {
                        try {
                            ks(userObj);
                            latch.countDown();
                        } catch (InterruptedException e) {
                            try {
                                latch.await();
                            } catch (InterruptedException ex) {
                                throw new RuntimeException(ex);
                            }
                            throw new RuntimeException(e);
                        }
                    });
                    t.start();

                }

            latch.await();
            System.out.println("xxxxxx");
//
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


    }


    public void ks(User userObj) throws InterruptedException {
        String userId = userObj.getUserPhone();
        Awemeks awemeksQuery = new Awemeks();
        awemeksQuery.setUserId(userObj.getUserPhone());
        List<Awemeks> awemeksList = awemeksService.findBy(awemeksQuery);
        for (Awemeks awemeks : awemeksList) {

            // 获取视频id
            String tvId = awemeks.getAwemeId();
            String id = awemeks.getId();
            if (mapKs.get(id+userId) == null) {
                mapKs.put(id+userId,"");
            }
            // 视频总评论数
            Integer cont = 0;
            Usercookie usercookie = new Usercookie();
            usercookie.setUserId(userId);
            usercookie.setType("3");
            usercookie.setStatus("1");
            List<Usercookie> usercookieList = usercookieService.findBy(usercookie);
            try{
                Thread.sleep(2000);
                cont = KsUtil.getCommentCont(awemeks.getAwemeId(),usercookieList);
                System.out.println("数量："+cont);

            }catch (Exception e){
//                if (errMap.get(tvId) == null) {
//                    errMap.put(tvId,1);
//                }else {
//                    errMap.put(tvId,errMap.get(tvId)+1);
//                }
                System.out.println("视频异常了！"+tvId);
                System.out.println(e.getMessage());
                continue;
            }
            Integer tvId1 = contMapKs.get(tvId+userId);
            if (tvId1 != null && tvId1 > 0){
                if (tvId1<cont) {
                    contMapKs.put(tvId+userId,cont);
                    try {
                        // 获取评论
                        List<Commentks> comments = KsUtil.getComment(awemeks,2,userId,usercookieList);
                        // 发送邮件
                        // 获取收件邮箱
                        if (comments != null) {
//                            User user = userService.selectUserByuserPhone(awemexhs.getUserId());
//                            Email_Code.sendMsg(user.getUserMail(),"跳转视频：<br>"+"http://47.119.20.222:9890/awemexhs.html?awemeId="+awemexhs.getAwemeId()+"<br>"+comments.toString(), "小红书"+tvId1+"/"+cont);
                            commentksService.addBatch(comments);
                        }
                    } catch (Exception e) {
                        System.out.println("发送邮件失败！！！"+e.getMessage());
                    }
                }else if(tvId1>cont){
                    contMapKs.put(tvId+userId,cont);
                }
            }else{
                contMapKs.put(tvId+userId,cont);
                // 初始化
//                XiaoHongUtil.getCommentXhs(awemexhs,5,userId);
                // 获取评论
//                    List<String> comments = DouYinUtil.getComment2(aweme);
//                        comments.stream().collect(Collectors.joining("<br>"));
                // 发送邮件
                try {
//                    Email_Code.sendMsg(tVs+"<br>"+comments.toString(), tvId1+"/"+cont);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
//            Thread.sleep(1000 * 5);
    }

//    @Scheduled(cron = "0/10 * * * * ?")
    public void yesNo(){
        Map<String,Integer> map = CommentController.usergetCommentMap;
        map.put("1",1);
        List<User> users = userService.selectUserAll();
        for (User user : users) {
            String userPhone = user.getUserPhone();
            Integer i = map.get(userPhone);
            if (i!=null){
                if(i==0){
                    map.remove(userPhone);
                    try {
                        Email_Code.sendMsg("1320136421@qq.com","账号停止运行请注意查看："+userPhone, "账号停止运行:"+userPhone);
                    } catch (Exception e) {
                        System.out.println("发送设备运行状态邮箱失败");
                    }
                }else {
                    map.put(userPhone,0);
                }

            }
        }
    }


    /**
     * 将一个List等分成n个list
     * @param source
     * @param n
     * @param <T>
     * @return
     */
    public static <T> List<List<T>> averageAssign(List<T> source, int n) {
        List<List<T>> result = new ArrayList<>();
        //(先计算出余数)
        int remainder = source.size() % n;
        //然后是商
        int number = source.size() / n;
        //偏移量
        int offset = 0;
        for (int i = 0; i < n; i++) {
            List<T> value;
            if (remainder > 0) {
                value = source.subList(i * number + offset, (i + 1) * number + offset + 1);
                remainder--;
                offset++;
            } else {
                value = source.subList(i * number + offset, (i + 1) * number + offset);
            }
            result.add(value);
        }
        return result;
    }
}
