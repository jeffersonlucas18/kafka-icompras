package io.github.cursos.icompras.pedido.config.representation;

public record ProdutoRepresentation(
        Long codigo,
        String nome,
        Double valorUnitario
){
}
