package com.dy.yzh.interceptor;

import com.auth0.jwt.interfaces.DecodedJWT;
import com.dy.yzh.utils.JWTUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;

public class JwtInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HashMap<String, String> map=new HashMap<>();
        String requestURI = request.getRequestURI();
        if (requestURI.equals("/auto/getCommentByUser")) {
            return true;
        }
        if (requestURI.equals("/auto/getCommentAllThis")) {
            return true;
        }
        if (requestURI.equals("/authors/fans")) {
            return true;
        }
        if (requestURI.equals("/wxzfb/getWxzfb")) {
            return true;
        }
        if (requestURI.equals("/auto/getCommentByUserXhs")) {
            return true;
        }
        if (requestURI.equals("/test/getCommentByUser")) {
            return true;
        }if (requestURI.equals("/test/ttt")) {
            return true;
        }
        if (requestURI.equals("/awemess/KeyAddAwee")) {
            return true;
        }
        if (requestURI.equals("/loose/getLooseUrl")) {
            return true;
        }
        if (requestURI.equals("/aaa/select")) {
            return true;
        }
        if (requestURI.equals("/aaa/notice")) {
            return true;
        }
        if (requestURI.equals("/aaa/updateadd")) {
            return true;
        }
        if (requestURI.equals("/user/commandTo")) {
            return true;
        }
        //从http请求头获取token
        String token = request.getHeader("token");
        try {
            //如果验证成功放行请求
            DecodedJWT verify = JWTUtil.verify(token);
            return true;
        }
        catch (Exception exception)
        {
            map.put("msg","验证失败："+exception);
            map.put("code","101");
        }
        String json = new ObjectMapper().writeValueAsString(map);
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json:charset=UTF=8");
        response.getWriter().println(json);
        return false;
    }
}
