
package com.coliber.coliber_api.model;

import jakarta.persistence.*;

@Entity
@Table(name = "detalle_carrito")
@IdClass(DetalleCarritoId.class)
public class DetalleCarrito {

    @Id
    @Column(name = "id_carrito")
    private Long idCarrito;

    @Id
    @Column(name = "id_libro")
    private Long idLibro;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @ManyToOne
    @JoinColumn(name = "id_carrito", insertable = false, updatable = false)
    private Carrito carrito;

    public DetalleCarrito() {
    }

    public Long getIdCarrito() {
        return idCarrito;
    }

    public void setIdCarrito(Long idCarrito) {
        this.idCarrito = idCarrito;
    }

    public Long getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(Long idLibro) {
        this.idLibro = idLibro;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Carrito getCarrito() {
        return carrito;
    }

    public void setCarrito(Carrito carrito) {
        this.carrito = carrito;
    }
}