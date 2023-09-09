package com.example.hairbackend.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;


@Configuration
public class SwaggerConfig {
    @Bean // swagger 문서 그룹화
    public GroupedOpenApi faceApi() {
        return GroupedOpenApi.builder()
                .group("face-api")
                .pathsToMatch("/face/**")
                .build();
    }
    @Bean // swagger 문서 그룹화
    public GroupedOpenApi userApi() {
        return GroupedOpenApi.builder()
                .group("user-api")
                .pathsToMatch("/user/**")
                .build();
    }

    @Bean // swagger 문서 그룹화
    public GroupedOpenApi reportApi() {
        return GroupedOpenApi.builder()
                .group("report-api")
                .pathsToMatch("/report/**")
                .build();
    }

    @Bean // swagger 문서 그룹화
    public GroupedOpenApi hairApi() {
        return GroupedOpenApi.builder()
                .group("hair-api")
                .pathsToMatch("/hairBook/**")
                .build();
    }

    @Bean // swagger 문서 그룹화
    public GroupedOpenApi notificationApi() {
        return GroupedOpenApi.builder()
                .group("notification-api")
                .pathsToMatch("/notification/**")
                .build();
    }

    @Bean // swagger 문서 그룹화
    public GroupedOpenApi editorApi() {
        return GroupedOpenApi.builder()
                .group("editor-api")
                .pathsToMatch("/api/v1/HairEditTool/**","/api/v2/HairEditTool/**")
                .build();
    }

    @Bean // swagger 기본 정보
    public OpenAPI openAPI() {
        return new OpenAPI()
                .components(new Components())
                .info(new Info().title("HaiR Backend API")
                        .description("HaiR Backend 서버 API 명세서")
                        .version("v0.0.1"));
    }

//    @Bean
//    public OperationCustomizer operationCustomizer() {
//        return (Operation operation, HandlerMethod handlerMethod) -> {
//            Parameter param = new Parameter()
//                    .in(ParameterIn.HEADER.toString())  // 전역 헤더 설정
//                    .schema(new StringSchema()._default("").name("AppID")) // default값 설정
//                    .name("AppID")
//                    .description("TEST AppID")
//                    .required(true);
//            operation.addParametersItem(param);
//            return operation;
//        };
//    }
}
