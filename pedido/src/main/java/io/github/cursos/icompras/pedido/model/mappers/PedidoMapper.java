package io.github.cursos.icompras.pedido.model.mappers;

import io.github.cursos.icompras.pedido.model.ItemPedido;
import io.github.cursos.icompras.pedido.model.Pedido;
import io.github.cursos.icompras.pedido.model.record.ItemPedidoRecord;
import io.github.cursos.icompras.pedido.model.record.PedidoRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

    ItemPedidoMapper ITEM_PEDIDO_MAPPER= Mappers.getMapper(ItemPedidoMapper.class);

    @Mapping(source = "itens", target = "itens", qualifiedByName = "mapItens")
    @Mapping(source = "dadosPagamento", target = "dadosPagamento")
    Pedido map(PedidoRecord pedidoRecord);

    @Named("mapItens")
    default List<ItemPedido> mapsItens(List<ItemPedidoRecord> itemPedidoRecords){
        return itemPedidoRecords.stream().map(ITEM_PEDIDO_MAPPER::map).collect(Collectors.toList());
    }
}
