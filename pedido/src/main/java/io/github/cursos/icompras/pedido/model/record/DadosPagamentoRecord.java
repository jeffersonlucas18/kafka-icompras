package io.github.cursos.icompras.pedido.model.record;

import io.github.cursos.icompras.pedido.model.enums.TipoPagamentoEnum;

public record DadosPagamentoRecord(
        String dados,
        TipoPagamentoEnum tipoPagamentoEnum
) {
}
