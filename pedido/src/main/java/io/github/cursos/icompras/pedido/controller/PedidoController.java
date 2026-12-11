package io.github.cursos.icompras.pedido.controller;


import io.github.cursos.icompras.pedido.model.record.PedidoRecord;
import io.github.cursos.icompras.pedido.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    public ResponseEntity criar(@RequestBody PedidoRecord pedidoRecord) {
        return null;
    }
}
