package com.psynote.psynote.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger配置
 */
@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("PsyNote 智能课堂笔记 API")
                        .version("1.0")
                        .description("智能课堂笔记系统RESTful API文档")
                        .contact(new Contact()
                                .name("PsyNote Team")
                                .email("support@psynote.com")));
    }
}
