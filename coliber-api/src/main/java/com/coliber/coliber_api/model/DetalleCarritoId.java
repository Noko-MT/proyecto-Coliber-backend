
package com.coliber.coliber_api.model;

import java.io.Serializable;
import java.util.Objects;

public class DetalleCarritoId implements Serializable {

    private Long idCarrito;
    private Long idLibro;

    public DetalleCarritoId() {
    }

    public DetalleCarritoId(Long idCarrito, Long idLibro) {
        this.idCarrito = idCarrito;
        this.idLibro = idLibro;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleCarritoId)) return false;

        DetalleCarritoId that = (DetalleCarritoId) o;

        return Objects.equals(idCarrito, that.idCarrito)
                && Objects.equals(idLibro, that.idLibro);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCarrito, idLibro);
    }
}