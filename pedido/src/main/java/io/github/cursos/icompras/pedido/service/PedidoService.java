package io.github.cursos.icompras.pedido.service;

import io.github.cursos.icompras.pedido.client.ServicoBancarioClient;
import io.github.cursos.icompras.pedido.model.Pedido;
import io.github.cursos.icompras.pedido.model.record.PedidoRecord;
import io.github.cursos.icompras.pedido.repository.ItemPedidoRepository;
import io.github.cursos.icompras.pedido.repository.PedidoRepository;
import io.github.cursos.icompras.pedido.validator.PedidoValidator;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final ItemPedidoRepository itemPedidoRepository;
    private final PedidoRepository pedidoRepository;
    private final PedidoValidator pedidoValidator;
    private final ServicoBancarioClient servicoBancarioClient;

    @Transactional
    public Pedido criarPedido(Pedido pedidoRecord) {
        pedidoValidator.validar(pedidoRecord);
        realizarSalvamentoPedido(pedidoRecord);
        enviarSolicitacaoPagamento(pedidoRecord);
        return pedidoRecord;
    }

    private void enviarSolicitacaoPagamento(Pedido pedidoRecord) {
        String chavePagamento = servicoBancarioClient.solicitarPagamento(pedidoRecord);
        pedidoRecord.setChavePagamento(chavePagamento);
    }

    private void realizarSalvamentoPedido(Pedido pedidoRecord) {
        pedidoRepository.save(pedidoRecord);
        itemPedidoRepository.saveAll(pedidoRecord.getItens());
    }

}
