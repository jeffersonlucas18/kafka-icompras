package io.github.cursos.icompras.pedido.validator;

import io.github.cursos.icompras.pedido.client.ClienteClient;
import io.github.cursos.icompras.pedido.client.ProdutoClient;
import io.github.cursos.icompras.pedido.config.representation.ProdutoRepresentation;
import io.github.cursos.icompras.pedido.model.ItemPedido;
import io.github.cursos.icompras.pedido.model.Pedido;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PedidoValidator {

    private final ProdutoClient produtoClient;
    private final ClienteClient clienteClient;

    public void validar(Pedido pedido) {
        Long codigoCliente = pedido.getCodigoCliente();
        validarCliente(codigoCliente);
        pedido.getItens().forEach(this::validarItem);
    }

    private void validarCliente(Long codigoCliente) {

    }

    private void validarItem(ItemPedido itemPedido) {

    }
}
