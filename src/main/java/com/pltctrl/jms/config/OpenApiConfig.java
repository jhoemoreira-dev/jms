package com.pltctrl.jms.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "JMS — API de Controle de Pallets",
                version = "v1",
                description = "API para autenticação, contagem diária e consulta e registro de pallets."
        )
)
public class OpenApiConfig {
}