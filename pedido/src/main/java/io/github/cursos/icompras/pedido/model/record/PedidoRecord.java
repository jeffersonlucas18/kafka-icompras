package io.github.cursos.icompras.pedido.model.record;

import java.util.List;

public record PedidoRecord(
    Long codigoCliente,
    List<ItemPedidoRecord> itens,
    DadosPagamentoRecord dadosPagamento
) {
}
