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
@Table(name = "pedido")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    //  PK
    @Column(name = "id_pedido")
    private Integer IDPedido;
    // ==============================================================================================================

    @Column(name = "fecha_pedido")
    private LocalDateTime fechaPedido;

    @NotNull
    @Size(max = 40, message = "El estado no puede superar 40 caracteres")
    @Column(nullable = false, length = 40)
    private String estado = "Pendiente";

    @Size(max = 100, message = "La referencia no puede superar 100 caracteres")
    @Column(unique = true, length = 100)
    private String referencia;

    @NotNull
    @PositiveOrZero(message = "El subtotal no puede ser negativo")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal subtotal;

    @PositiveOrZero(message = "El descuento no puede ser negativo")
    @Column(precision = 10, scale = 2)
    private BigDecimal descuento = BigDecimal.ZERO;

    @Column(name = "costo_envio", precision = 10, scale = 2)
    @PositiveOrZero(message = "El costo de envío no puede ser negativo")
    private BigDecimal costoEnvio = BigDecimal.ZERO;

    @NotNull
    @PositiveOrZero(message = "El total no puede ser negativo")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal total;

    @Size(max = 50, message = "El método de pago no puede superar 50 caracteres")
    @NotNull
    @Column(name = "metodo_pago", nullable = false, length = 50)
    private String metodoPago;

    // ========================================================

    //  FK
    @Column(name = "id_usuario", nullable = false, length = 128)
    @NotNull(message = "El usuario del pedido es obligatorio")
    private String idUsuario;

    @Column(name = "id_direccion", nullable = false)
    @NotNull(message = "La dirección del pedido es obligatoria")
    @Positive(message = "El id de la dirección debe ser positivo")
    private Integer idDireccion;

   //=========================================================

    @OneToMany(
            mappedBy = "pedido",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )

    private List<DetallePedido> detalles;

    @PrePersist
    protected void onCreate() {
        if (fechaPedido == null) {
            fechaPedido = LocalDateTime.now();
        }
    }



   //  getters / setters

    public Integer getIDPedido() {
        return IDPedido;
    }

    public void setIDPedido(Integer IDPedido) {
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

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(Integer idDireccion) {
        this.idDireccion = idDireccion;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }
}
