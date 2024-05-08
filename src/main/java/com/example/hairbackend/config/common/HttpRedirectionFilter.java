//package com.example.hairbackend.config.common;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Component;
//
//import javax.servlet.*;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
//@Slf4j
//@Component
//public class HttpRedirectionFilter implements Filter {
//    @Override
//    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
//            throws IOException, ServletException {
//        HttpServletRequest request = (HttpServletRequest) req;
//        HttpServletResponse response = (HttpServletResponse) res;
//        String originalUrl = request.getRequestURL().toString();
//        log.info("before redirect: "+originalUrl);
//        log.info("before redirect port: " + request.getServerPort());
//        log.info("before redirect isSecure: " + request.isSecure());
//
//        if (!request.isSecure()) {  // HTTP 요청인 경우에만 리다이렉트
//            String redirectUrl = "https://dev.hairbe.co.kr" + request.getRequestURI();
//            log.info("after redirect: "+redirectUrl);
//            response.sendRedirect(redirectUrl);
//        } else {
//            chain.doFilter(req, res);  // HTTPS 요청은 체인을 계속 진행
//        }
//    }
//}
