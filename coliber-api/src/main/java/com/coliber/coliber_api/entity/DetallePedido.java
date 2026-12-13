package com.coliber.coliber_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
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

    @NotNull(message = "La cantidad es obligatoria")
    @Positive(message = "La cantidad debe ser mayor que cero")
    private Integer cantidad;

    @Column(name = "precio_unitario")
    @NotNull(message = "El precio unitario es obligatorio")
    @PositiveOrZero(message = "El precio unitario no puede ser negativo")
    private BigDecimal precioUnitario;

    @NotNull(message = "El subtotal es obligatorio")
    @PositiveOrZero(message = "El subtotal no puede ser negativo")
    private BigDecimal subtotal;
    @ManyToOne

    // ============================================================================================================

    //  FK
    @JoinColumn(name = "id_pedido")
    @JsonIgnore
    private Pedido pedido;

    @Column(name = "id_libro")
    @NotNull(message = "El libro es obligatorio")
    @Positive(message = "El id del libro debe ser positivo")
    private Long idLibro;


    //  getters / setters

    public Long getIDDetalle() {
        return IDDetalle;
    }

    public void setIDDetalle(Long IDDetalle) {
        this.IDDetalle = IDDetalle;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Long getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Long idLibro) {
        this.idLibro = idLibro;
    }


}
