package io.github.cursos.icompras.pedido.service;

import io.github.cursos.icompras.pedido.model.Pedido;
import io.github.cursos.icompras.pedido.model.record.PedidoRecord;
import io.github.cursos.icompras.pedido.repository.ItemPedidoRepository;
import io.github.cursos.icompras.pedido.repository.PedidoRepository;
import io.github.cursos.icompras.pedido.validator.PedidoValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final ItemPedidoRepository itemPedidoRepository;
    private final PedidoRepository pedidoRepository;
    private final PedidoValidator pedidoValidator;

    public Pedido criarPedido(Pedido pedidoRecord) {
        pedidoRepository.save(pedidoRecord);
        itemPedidoRepository.saveAll(pedidoRecord.getItens());
        return pedidoRecord;
    }

}
