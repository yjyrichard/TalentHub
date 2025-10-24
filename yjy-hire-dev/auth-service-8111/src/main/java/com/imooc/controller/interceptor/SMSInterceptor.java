//package com.imooc.controller.interceptor;
//
//import com.imooc.base.BaseInfoProperties;
//import com.imooc.utils.IPUtil;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.web.servlet.HandlerInterceptor;
//import org.springframework.web.servlet.ModelAndView;
//
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
///**
// * @Classname SMSInterceptor
// * @Description SMS拦截器
// * @Date 2025/9/6 07:11
// * @Created by YangJiaYu
// */
//@Slf4j
//public class SMSInterceptor extends BaseInfoProperties implements HandlerInterceptor {
//
//    @Override
//    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
//        throws Exception {
//
//        // 获得用户ip
//        String userIp = IPUtil.getRequestIp(request);
//        // 获得用于判断的boolean
//        boolean ipExist = redis.keyIsExist(MOBILE_SMSCODE+":"+userIp);
//        if (!ipExist) {
//            log.error("短信发送频率太高了~~！！");
//            return false;
//        }
//
//        /**
//         * false: 请求被拦截
//         * true: 放行,请求验证通过
//         */
//        return true;
//    }
//
//    @Override
//    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
//        throws Exception {
//        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
//    }
//
//    @Override
//    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
//        ModelAndView modelAndView) throws Exception {
//        HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
//    }
//}
