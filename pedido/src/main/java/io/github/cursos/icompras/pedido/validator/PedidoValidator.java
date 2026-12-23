package io.github.cursos.icompras.pedido.validator;

import feign.FeignException;
import io.github.cursos.icompras.pedido.client.ClienteClient;
import io.github.cursos.icompras.pedido.client.ProdutoClient;
import io.github.cursos.icompras.pedido.config.representation.ClienteRepresentation;
import io.github.cursos.icompras.pedido.config.representation.ProdutoRepresentation;
import io.github.cursos.icompras.pedido.model.ItemPedido;
import io.github.cursos.icompras.pedido.model.Pedido;
import io.github.cursos.icompras.pedido.model.validators.ValidatorExecption;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class PedidoValidator {

    private final ProdutoClient produtoClient;
    private final ClienteClient clienteClient;

    public void validar(Pedido pedido) {
        Long codigoCliente = pedido.getCodigoCliente();
        validarCliente(codigoCliente);
        pedido.getItens().forEach(this::validarItem);
    }

    private void validarCliente(Long codigoCliente) {
        try {
            ResponseEntity<ClienteRepresentation> response = clienteClient.obterCliente(codigoCliente);
            ClienteRepresentation cliente = response.getBody();
            log.info("Cliente de codigo encontrado {}", codigoCliente);
        }catch (FeignException.NotFound e) {
           String message = String.format("Cliente de codigo não encontrado %d ", codigoCliente);
            throw new ValidatorExecption(message, "codigoCliente", codigoCliente.toString());

        }
    }

    private void validarItem(ItemPedido itemPedido) {
        try {
            ResponseEntity<ProdutoRepresentation> response = produtoClient.obterProduto(itemPedido.getCodigoProduto());
            ProdutoRepresentation produto = response.getBody();
            log.info("Produto de codigo encontrado {}", itemPedido.getCodigoProduto());
        }catch (FeignException.NotFound e) {
            e.printStackTrace();
            String message = String.format("Produto de codigo não encontrado %d ", itemPedido.getCodigoProduto());
            throw new ValidatorExecption(message, "codigoProduto", itemPedido.getCodigoProduto().toString());
        }
    }
}
