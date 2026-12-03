package com.coliber.coliber_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Pedido")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    //  PK
    @Column(name = "ID_pedido")
    private Long IDPedido;
    // ==============================================================================================================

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

    // ========================================================

    //  FK
    @Column(name = "id_usuario")
    private Long idUsuario;

    @Column(name = "id_direccion")
    private Long idDireccion;

   //=========================================================

    @OneToMany(
            mappedBy = "pedido",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )

    private List<DetallePedido> detalles;

}