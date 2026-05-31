package com.dy.yzh.utils;


import com.jcraft.jsch.*;

import java.io.InputStream;

public class SshUtil {
    public static void commandTo(String host){
//        String host = "121.40.44.213";
        String user = "root";
        String pass = "Yzh1320136421";
        int port = 22;
        String command = "netstat -anp |grep 8080";

        try {
            JSch jsch = new JSch();
            Session session = jsch.getSession(user, host, port);
            session.setPassword(pass);
            session.setConfig("StrictHostKeyChecking", "no");
            session.connect();

            Channel channel = session.openChannel("exec");
            ((ChannelExec) channel).setCommand(command);
            channel.setInputStream(null);
            ((ChannelExec) channel).setErrStream(System.err);

            InputStream in = channel.getInputStream();
            channel.connect();

            byte[] tmp = new byte[1024];
            while (true) {
                while (in.available() > 0) {
                    int i = in.read(tmp, 0, 1024);
                    if (i < 0) break;
                    String str = new String(tmp, 0, i);
                    if(str.contains("/java")){
                        str = str.split("/java")[0];
                        int lastSpaceIndex = str.lastIndexOf(' ');
                        if (lastSpaceIndex != -1) {
//                            String beforeLastSpace = str.substring(0, lastSpaceIndex);
                            String afterLastSpace = str.substring(lastSpaceIndex + 1);
                            // 获取端口后执行其他代码
                            ((ChannelExec) channel).setCommand("kill -9 "+afterLastSpace);
                            channel.connect();

                            Session sessionNew = jsch.getSession(user, host, port);
                            sessionNew.setPassword(pass);
                            sessionNew.setConfig("StrictHostKeyChecking", "no");
                            sessionNew.connect();

                            Channel channelNew = sessionNew.openChannel("exec");
                            channelNew.setInputStream(null);
                            ((ChannelExec) channelNew).setCommand("nohup java -jar dy-0.0.1-SNAPSHOT.jar >/dev/null 2>&1&");
                            channelNew.connect();
                            channelNew.disconnect();
                            sessionNew.disconnect();
                            break;
//                            System.out.println("在最后一个空格之后的字符串:" + afterLastSpace);
                        } else {
//                            System.out.println("字符串中没有空格");
                        }
                    }
                    //获取输出端口

//                    System.out.print(new String(tmp, 0, i));
                }
                if (channel.isClosed()) {
//                    System.out.println("exit-status: " + channel.getExitStatus());
                    break;
                }
                try {
                    Thread.sleep(1000);
                } catch (Exception ee) {
                }
            }
            channel.disconnect();
            session.disconnect();
        } catch (Exception e) {
            throw new RuntimeException("重启失败");
        }
    }
    public static void main(String[] args) {
        String host = "8.130.65.118";
//        String host = "121.40.44.213";
        String user = "root";
        String pass = "Yzh1320136421";
        int port = 22;
        String command = "netstat -anp |grep 8080";

        try {
            JSch jsch = new JSch();
            Session session = jsch.getSession(user, host, port);
            session.setPassword(pass);
            session.setConfig("StrictHostKeyChecking", "no");
            session.connect();

            Channel channel = session.openChannel("exec");
            ((ChannelExec) channel).setCommand(command);
            channel.setInputStream(null);
            ((ChannelExec) channel).setErrStream(System.err);

            InputStream in = channel.getInputStream();
            channel.connect();

            byte[] tmp = new byte[1024];
            while (true) {
                while (in.available() > 0) {
                    int i = in.read(tmp, 0, 1024);
                    if (i < 0) {
                        break;
                    }
                    String str = new String(tmp, 0, i);
                    if(str.contains("/java")){
                        str = str.split("/java")[0];
                        int lastSpaceIndex = str.lastIndexOf(' ');
                        if (lastSpaceIndex != -1) {
//                            String beforeLastSpace = str.substring(0, lastSpaceIndex);
                            String afterLastSpace = str.substring(lastSpaceIndex + 1);
                            // 获取端口后执行其他代码
                            ((ChannelExec) channel).setCommand("kill -9 "+afterLastSpace);
                            channel.connect();

                            Session sessionNew = jsch.getSession(user, host, port);
                            sessionNew.setPassword(pass);
                            sessionNew.setConfig("StrictHostKeyChecking", "no");
                            sessionNew.connect();

                            Channel channelNew = sessionNew.openChannel("exec");
                            channelNew.setInputStream(null);
                            ((ChannelExec) channelNew).setCommand("nohup java -jar dy-0.0.1-SNAPSHOT.jar >/dev/null 2>&1&");
                            channelNew.connect();
                            channelNew.disconnect();
                            sessionNew.disconnect();
                            break;
//                            System.out.println("在最后一个空格之后的字符串:" + afterLastSpace);
                        } else {
                            throw new RuntimeException("字符串中没有空格");
                        }
                    }
                    //获取输出端口

//                    System.out.print(new String(tmp, 0, i));
                }
                if (channel.isClosed()) {
                    System.out.println("exit-status: " + channel.getExitStatus());
                    break;
                }
                try {
                    Thread.sleep(1000);
                } catch (Exception ee) {
                }
            }
            channel.disconnect();
            session.disconnect();
        } catch (Exception e) {
            throw new RuntimeException("重启失败"+e.getMessage());
        }
    }
}
