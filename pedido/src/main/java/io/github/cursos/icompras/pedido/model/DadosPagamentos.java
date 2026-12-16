package io.github.cursos.icompras.pedido.model;

import io.github.cursos.icompras.pedido.model.enums.TipoPagamentoEnum;
import lombok.Data;

@Data
public class DadosPagamentos {
    private String dados;
    private TipoPagamentoEnum tipoPagamentoEnum;

}
