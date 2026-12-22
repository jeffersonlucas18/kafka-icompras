package io.github.cursos.icompras.pedido.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "io.github.cursos.icompras.pedido.client")
public class ClientConfig {
}
