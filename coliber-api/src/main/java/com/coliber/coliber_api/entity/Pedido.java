package com.coliber.coliber_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Pedido")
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

    @Size(max = 50, message = "El estado no puede superar 50 caracteres")
    private String estado;

    @Size(max = 150, message = "La referencia no puede superar 150 caracteres")
    private String referencia;

    @PositiveOrZero(message = "El subtotal no puede ser negativo")
    private BigDecimal subtotal;

    @PositiveOrZero(message = "El descuento no puede ser negativo")
    private BigDecimal descuento;

    @Column(name = "costo_envio")
    @PositiveOrZero(message = "El costo de envío no puede ser negativo")
    private BigDecimal costoEnvio;

    @PositiveOrZero(message = "El total no puede ser negativo")
    private BigDecimal total;

    @Size(max = 50, message = "El método de pago no puede superar 50 caracteres")
    @Column(name = "metodo_pago")
    private String metodoPago;

    // ========================================================

    //  FK
    @Column(name = "id_usuario")
    @NotNull(message = "El usuario del pedido es obligatorio")
    @Positive(message = "El id del usuario debe ser positivo")
    private Long idUsuario;

    @Column(name = "id_direccion")
    @NotNull(message = "La dirección del pedido es obligatoria")
    @Positive(message = "El id de la dirección debe ser positivo")
    private Long idDireccion;

   //=========================================================

    @OneToMany(
            mappedBy = "pedido",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )

    private List<DetallePedido> detalles;



   //  getters / setters

    public Long getIDPedido() {
        return IDPedido;
    }

    public void setIDPedido(Long IDPedido) {
        this.IDPedido = IDPedido;
    }

    public LocalDateTime getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(LocalDateTime fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public void setDescuento(BigDecimal descuento) {
        this.descuento = descuento;
    }

    public BigDecimal getCostoEnvio() {
        return costoEnvio;
    }

    public void setCostoEnvio(BigDecimal costoEnvio) {
        this.costoEnvio = costoEnvio;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Long getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(Long idDireccion) {
        this.idDireccion = idDireccion;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }
}
