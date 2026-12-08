package io.gruposousa.icompras.produtos.controller;

import io.gruposousa.icompras.produtos.model.Produto;
import io.gruposousa.icompras.produtos.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping("salvar.json")
    public ResponseEntity<Produto> salvar(@RequestBody Produto produto) {
        return ResponseEntity.ok(produtoService.salvar(produto));
    }

    @GetMapping("{codigo}.json")
    public ResponseEntity<Optional<Produto>> obterDados(@PathVariable("codigo") Long codigo) {
        return ResponseEntity.ok(produtoService.obterPorCodigo(codigo));
    }
}
