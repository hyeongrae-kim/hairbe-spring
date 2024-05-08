package com.example.hairbackend.config.common;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Slf4j
@Component
public class HttpRedirectionFilter implements Filter {
    @Value("${redirection.specific-ip}")
    private String specificRedirectionIp;

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        String originalUrl = request.getRequestURL().toString();
        if (!request.isSecure() && originalUrl.contains(specificRedirectionIp)) {  // HTTP 요청인 경우에만 리다이렉트
            log.info("not secure request: " + originalUrl);
            String redirectUrl = "https://dev.hairbe.co.kr" + request.getRequestURI();
            response.sendRedirect(redirectUrl);
        } else {
            chain.doFilter(req, res);  // HTTPS 요청은 체인을 계속 진행
        }
    }
}
