package io.gruposousa.icompras.clientes.controller;


import io.gruposousa.icompras.clientes.model.Cliente;
import io.gruposousa.icompras.clientes.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping("/salvar.json")
    public ResponseEntity<Cliente> cadastrar(@RequestBody Cliente cliente) {
        return ResponseEntity.ok(clienteService.salvar(cliente));
    }

    @GetMapping("/{codigo}.json")
    public ResponseEntity<Optional<Cliente>> obterCliente(@PathVariable Long codigo) {
        return ResponseEntity.ok(clienteService.obterCliente(codigo));
    }
}
