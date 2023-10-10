package com.example.hairbackend.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.*;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;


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

    @Bean // swagger 문서 그룹화
    public GroupedOpenApi test() {
        return GroupedOpenApi.builder()
                .group("test-api")
                .pathsToMatch("/login/**")
                .build();
    }

    @Bean
    public OpenAPI openAPI() {
        Info info = new Info()
                .title("HaiR Backend API")
                .description("HaiR Backend 서버 API 명세서")
                .version("v0.0.1");

        OAuthFlow oAuthFlow = new OAuthFlow()
                .tokenUrl("${spring.security.oauth2.client.token-uri}")
                .scopes(new Scopes()
                        .addString("read", "for read operations")
                        .addString("write", "for write operations")
                );
        OAuthFlows oAuthFlows = new OAuthFlows()
                .clientCredentials(oAuthFlow);

        Components components = new Components().addSecuritySchemes("spring_oauth", new SecurityScheme()
                .type(SecurityScheme.Type.OAUTH2)
                .description("Oauth2 flow")
                .flows(oAuthFlows));

        return new OpenAPI()
                .components(components)
                .security(Arrays.asList(new SecurityRequirement().addList("spring_oauth")))
                .info(info)
                ;

    }
}
