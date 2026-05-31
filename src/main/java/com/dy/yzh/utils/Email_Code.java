package com.dy.yzh.utils;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Date;
import java.util.Properties;

/***
 * @Date(时间)2023-05-12
 * @Author xx
 *
 *
 *
 * 发送邮件
 */
public class Email_Code {

    /**
     *
     * 配置发送基本参数
     * 发件人邮箱的SMTP服务器地址
     * 前三个不可更改
     *
     * */
//    private final static String MyEmail = "yangzhenghui202312@163.com";//开启授权码的邮箱
    private final static String MyEmail = "18028558651@163.com";//开启授权码的邮箱
//    private final static String AuthorizationCode = "YBWWMGPEPJZEYUDJ";//授权码
    private final static String AuthorizationCode = "UVDIHOZBYXOYDZUD";//授权码
    private final static String SMTPEmail = "smtp.163.com";// 网易163邮箱的 SMTP 服务器地址
    private static String harvestEmail = "1320136421@qq.com";// 收件人邮箱

    public static void sendMsg(String email,String msg,String cont) throws Exception {
        //创建连接邮件服务器的参数配置
        Properties props = new Properties();// 参数配置
        props.setProperty("mail.smtp.host", SMTPEmail);// 发件人的邮箱的 SMTP 服务器地址
        props.setProperty("mail.smtp.auth", "true");// 需要请求认证
        props.setProperty("mail.transport.protocol", "smtp");
        props.setProperty("mail.smtp.ssl.enable",  "true");
        //如果使用的是465或995端口，需要设置SSL连接，添加下面两行，设置mail.smtp.socketFactory.class
        //不加下面两行用的是明文传输，也就是默认的25端口
        props.setProperty("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        props.setProperty("mail.smtp.port", "994");
        //根据配置创建会话对象和邮件服务器交互
        Session session = Session.getInstance(props);
        session.setDebug(true);// 设置为debug模式, 可以查看详细的发送日志
        //创建邮件
        MimeMessage message = createEmail(session, MyEmail, email,msg,cont);
        //使用Session获取邮件传输对象
        Transport transport = session.getTransport();
        //使用邮箱账号和密码连接邮件服务器
        transport.connect(MyEmail, AuthorizationCode);
        //发送邮件
        transport.sendMessage(message, message.getAllRecipients());
        //关闭连接
        transport.close();
    }

    /**
     *
     * 创建邮件
     *
     * */
    public static MimeMessage createEmail(Session session, String sendMail, String receiveMail,String msg,String cont) throws Exception {
        //创建一封邮件
        MimeMessage message = new MimeMessage(session);
        //发件人
        message.setFrom(new InternetAddress(sendMail, MyEmail, "UTF-8"));
        //收件人
        message.setRecipient(MimeMessage.RecipientType.TO, new InternetAddress(receiveMail, "1320136421@qq.com", "UTF-8"));
        //邮件主题
        message.setSubject(cont, "UTF-8");
        //邮件正文
        message.setContent(msg, "text/html;charset=UTF-8");
        //设置发件时间
        message.setSentDate(new Date());
        //保存设置
        message.saveChanges();
        return message;
    }

//    public static void main(String[] args) throws Exception {
//        //创建连接邮件服务器的参数配置
//        Properties props = new Properties();// 参数配置
//        props.setProperty("mail.smtp.host", SMTPEmail);// 发件人的邮箱的 SMTP 服务器地址
//        props.setProperty("mail.smtp.auth", "true");// 需要请求认证
//        props.setProperty("mail.transport.protocol", "smtp");
//        //如果使用的是465或995端口，需要设置SSL连接，添加下面两行，设置mail.smtp.socketFactory.class
//        //不加下面两行用的是明文传输，也就是默认的25端口
//        props.setProperty("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
//        props.setProperty("mail.smtp.port", "994");
//        //根据配置创建会话对象和邮件服务器交互
//        Session session = Session.getInstance(props);
//        session.setDebug(true);// 设置为debug模式, 可以查看详细的发送日志
//        //创建邮件
//        MimeMessage message = createEmail(session, MyEmail, harvestEmail,"dfdfdsfdfsfs","454544");
//        //使用Session获取邮件传输对象
//        Transport transport = session.getTransport();
//        //使用邮箱账号和密码连接邮件服务器
//        transport.connect(MyEmail, AuthorizationCode);
//        //发送邮件
//        transport.sendMessage(message, message.getAllRecipients());
//        //关闭连接
//        transport.close();
//    }

}
