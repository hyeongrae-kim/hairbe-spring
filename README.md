# HairBe

헤어비 앱의 Spring API 서버입니다. 앱(Flutter) 코드는 [hairbe-flutter](https://github.com/hyeongrae-kim/hairbe-flutter)에 있습니다.

<br>

## 기술 스택

**언어, 프레임워크**\
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white) ![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-6DB33F?style=for-the-badge&logo=spring&logoColor=white) ![Python](https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white) ![FastAPI](https://img.shields.io/badge/FastAPI-009688?style=for-the-badge&logo=fastapi&logoColor=white)

**데이터베이스, 메시지 큐**\
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white) ![Redis](https://img.shields.io/badge/Redis-FF4438?style=for-the-badge&logo=redis&logoColor=white) ![RabbitMQ](https://img.shields.io/badge/RabbitMQ-FF6600?style=for-the-badge&logo=rabbitmq&logoColor=white)

**AI**\
![Stable Diffusion](https://img.shields.io/badge/Stable%20Diffusion-8B5CF6?style=for-the-badge)

**인프라, 배포**\
![Amazon EC2](https://img.shields.io/badge/Amazon%20EC2-FF9900?style=for-the-badge) ![Amazon S3](https://img.shields.io/badge/Amazon%20S3-569A31?style=for-the-badge) ![Amazon RDS](https://img.shields.io/badge/Amazon%20RDS-527FFF?style=for-the-badge) ![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white) ![GitHub Actions](https://img.shields.io/badge/GitHub%20Actions-2088FF?style=for-the-badge&logo=githubactions&logoColor=white)

<br>

## 아키텍처

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/architecture-dark.png">
  <img src="docs/architecture.png" width="100%" alt="Flutter 앱이 REST로 Spring API 서버를 호출하고, API 서버가 RabbitMQ에 작업을 넣으면 FastAPI 얼굴 분석 서버와 Stable Diffusion 헤어 생성 서버(Spot EC2)가 처리하는 구조. 앱은 S3에 이미지를 직접 올리고 받으며, API 서버는 RDS(MySQL)를 쓰고 Firebase Cloud Messaging으로 푸시 알림을 보낸다. CloudWatch 알람이 EventBridge와 Lambda를 거쳐 헤어 생성 서버로 이어지고, Sentry, Discord, CloudWatch로 모니터링한다. GitHub에 push하면 GitHub Actions가 빌드 결과를 S3에 올리고, CodeDeploy가 API 서버에 Blue/Green 방식으로 배포한다.">
</picture>
