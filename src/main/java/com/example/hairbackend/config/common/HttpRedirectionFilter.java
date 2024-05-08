package com.example.hairbackend.config.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Slf4j
@Component
public class HttpRedirectionFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        String originalUrl = request.getRequestURL().toString();
        log.info("before redirect: "+originalUrl);
        String redirectUrl = "https://dev.hairbe.co.kr" + request.getRequestURI();
        log.info("after redirect: "+redirectUrl);
        response.sendRedirect(redirectUrl);
    }
}
