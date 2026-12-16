package io.github.cursos.icompras.pedido.model;

import io.github.cursos.icompras.pedido.model.enums.StatusPedido;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Table(name = "pedidos")
@Entity
@NoArgsConstructor
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer codigo;

    @Column(name = "codigo_cliente", nullable = false)
    private Long codigoCliente;

    @Column(name = "data_pedido", nullable = false)
    private LocalDateTime dataPedido;

    @Column(name = "chave_pagamento", columnDefinition = "text")
    private String chavePagamento;

    @Column(name = "observacoes", columnDefinition = "text")
    private String observacoes;

    @Column(name = "status", length = 20)
    @Enumerated(EnumType.STRING)
    private StatusPedido status;

    @Column(name = "total", precision = 16, scale = 2, nullable = false)
    private BigDecimal total;

    @Column(name = "codigo_rastreio", length = 255)
    private String codigoRastreio;

    @Column(name = "url_nf", columnDefinition = "text")
    private String urlNf;

    @Transient
    private DadosPagamentos dadosPagamento;

    @OneToMany(mappedBy = "codigoPedido")
    private List<ItemPedido> itens;
}
