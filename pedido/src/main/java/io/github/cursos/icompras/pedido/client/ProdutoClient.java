package io.github.cursos.icompras.pedido.client;

import io.github.cursos.icompras.pedido.config.representation.ProdutoRepresentation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "${icompra.pedidos.clients.produtos.name}", url = "${icompra.pedidos.clients.produtos.url}")
public interface ProdutoClient {

    @GetMapping("/produtos/{codigo}.json")
    ResponseEntity<ProdutoRepresentation> obterProduto(@PathVariable("codigo") Long codigo);
}
