package io.github.cursos.icompras.pedido.model.mappers;

import io.github.cursos.icompras.pedido.model.ItemPedido;
import io.github.cursos.icompras.pedido.model.record.ItemPedidoRecord;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ItemPedidoMapper {
    ItemPedido map(ItemPedidoRecord itemPedido);
}
