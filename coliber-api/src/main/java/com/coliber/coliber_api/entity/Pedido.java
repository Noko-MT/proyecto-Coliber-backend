package com.coliber.coliber_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "pedido")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private Long idPedido;

    @Column(name = "id_cliente")
    private Long idCliente;

    @Column(name = "id_direccion")
    private Long idDireccion;

    @Column(name = "fecha_pedido")
    private LocalDateTime fechaPedido;

    private String estado;

    private String referencia;

    private BigDecimal subtotal;

    private BigDecimal descuento;

    @Column(name = "costo_envio")
    private BigDecimal costoEnvio;

    private BigDecimal total;

    @Column(name = "metodo_pago")
    private String metodoPago;

    @OneToMany(
            mappedBy = "pedido",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<DetallePedido> detalles;
}