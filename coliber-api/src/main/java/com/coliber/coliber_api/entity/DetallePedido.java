package com.coliber.coliber_api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "Detalle_Pedido")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    //  PK
    @Column(name = "ID_detalle")
    private Long IDDetalle;
    // ==============================================================================================================

    private Integer cantidad;

    @Column(name = "precio_unitario")
    private BigDecimal precioUnitario;

    private BigDecimal subtotal;
    @ManyToOne

    // ============================================================================================================

    //  FK
    @JoinColumn(name = "id_pedido")
    private Pedido pedido;

    @Column(name = "id_libro")
    private Long idLibro;
}