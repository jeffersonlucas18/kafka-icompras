package io.github.cursos.icompras.pedido.model.mappers;

import io.github.cursos.icompras.pedido.model.Pedido;
import io.github.cursos.icompras.pedido.model.record.PedidoRecord;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PedidoMapper {
    Pedido map(PedidoRecord pedidoRecord);
}
