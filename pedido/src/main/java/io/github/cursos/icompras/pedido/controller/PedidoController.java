package io.github.cursos.icompras.pedido.controller;


import io.github.cursos.icompras.pedido.model.mappers.PedidoMapper;
import io.github.cursos.icompras.pedido.model.record.ErrorRespostaRecord;
import io.github.cursos.icompras.pedido.model.record.PedidoRecord;
import io.github.cursos.icompras.pedido.model.validators.ValidatorExecption;
import io.github.cursos.icompras.pedido.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;
    private final PedidoMapper pedidoMapper;

    @PostMapping("/salvar.json")
    public ResponseEntity<Object> criar(@RequestBody PedidoRecord pedidoRecord) {
        try {
            var pedido = pedidoMapper.map(pedidoRecord);
            var novo = pedidoService.criarPedido(pedido);
            return ResponseEntity.ok(novo);
        } catch (ValidatorExecption e) {
            var error = new ErrorRespostaRecord("Error validacao", e.getField(), e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}
