package io.github.cursos.icompras.pedido.model.mappers;

import io.github.cursos.icompras.pedido.model.ItemPedido;
import io.github.cursos.icompras.pedido.model.Pedido;
import io.github.cursos.icompras.pedido.model.enums.StatusPedido;
import io.github.cursos.icompras.pedido.model.record.ItemPedidoRecord;
import io.github.cursos.icompras.pedido.model.record.PedidoRecord;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.time.LocalDateTime;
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

    @AfterMapping
    default void afterMapping(@MappingTarget Pedido pedido) {
        pedido.setStatus(StatusPedido.REALIZADO);
        pedido.setDataPedido(LocalDateTime.now());

        var totalPedido = pedido.getItens().stream().map(map -> {
            return map.getValorUnitario().multiply(new BigDecimal(map.getQuantidade()));
        }).reduce(BigDecimal.ZERO, BigDecimal::add).abs();

        pedido.getItens().forEach(item -> item.setPedido(pedido));
        pedido.setTotal(totalPedido);
    }
}
