package io.github.cursos.icompras.pedido.model.record;

import java.math.BigDecimal;

public record ItemPedidoRecord(
        Long codigoProduto,
        Long quantidade,
        BigDecimal valorUnitario
) {
}
