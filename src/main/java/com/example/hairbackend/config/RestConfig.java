package com.example.hairbackend.config;

import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RestConfig {

    @Bean
    public void setupSshTunnel() {
        JSch jsch = new JSch();
        try {
            // 비공개 키 로드
            jsch.addIdentity("/home/ec2-user/.ssh/restkey/id_rsa");

            // 세션 생성
            Session session = jsch.getSession("hwichanjeon", "prod-hairbe-api", 15072);
            session.setConfig("StrictHostKeyChecking", "no");

            // 포워딩 설정: 로컬 포트 9090을 원격 호스트의 포트 8080으로 매핑
            session.setPortForwardingL(9090, "localhost", 8080);
            session.connect();

            // 로깅 또는 기타 설정을 추가할 수 있습니다.
            System.out.println("SSH Tunnel established successfully");
        } catch (Exception e) {
            System.err.println("Error establishing SSH tunnel: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
