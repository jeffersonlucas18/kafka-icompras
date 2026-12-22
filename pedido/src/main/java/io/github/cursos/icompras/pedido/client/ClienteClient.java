package io.github.cursos.icompras.pedido.client;

import io.github.cursos.icompras.pedido.config.representation.ClienteRepresentation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "${icompra.pedidos.clients.clientes.name}", url = "${icompra.pedidos.clients.clientes.url}")
public interface ClienteClient {
    @GetMapping("/clientes/{codigo}.json")
    ResponseEntity<ClienteRepresentation> obterCliente(@PathVariable Long codigo);
}
