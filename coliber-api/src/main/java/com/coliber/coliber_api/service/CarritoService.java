
package com.coliber.coliber_api.service;

import com.coliber.coliber_api.model.Carrito;
import com.coliber.coliber_api.model.Cliente;
import com.coliber.coliber_api.model.DetalleCarrito;
import com.coliber.coliber_api.model.Libro;
import com.coliber.coliber_api.repository.CarritoRepository;
import com.coliber.coliber_api.repository.ClienteRepository;
import com.coliber.coliber_api.repository.DetalleCarritoRepository;
import com.coliber.coliber_api.repository.LibroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final ClienteRepository clienteRepository;
    private final DetalleCarritoRepository detalleCarritoRepository;
    private final LibroRepository libroRepository;

    public CarritoService(
            CarritoRepository carritoRepository,
            ClienteRepository clienteRepository,
            DetalleCarritoRepository detalleCarritoRepository,
            LibroRepository libroRepository) {
        this.carritoRepository = carritoRepository;
        this.clienteRepository = clienteRepository;
        this.detalleCarritoRepository = detalleCarritoRepository;
        this.libroRepository = libroRepository;
    }

    public List<DetalleCarrito> obtenerPorUsuario(String idUsuario) {
        Carrito carrito = carritoRepository.findByClienteIdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("El usuario no tiene un carrito"));

        return detalleCarritoRepository.findByIdCarrito(carrito.getIdCarrito());
    }

    @Transactional
    public DetalleCarrito agregarLibro(String idUsuario, Integer idLibro, Integer cantidad) {

        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }

        Cliente cliente = clienteRepository.findById(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("El cliente no existe"));

        Carrito carrito = carritoRepository.findByClienteIdUsuario(idUsuario)
                .orElseGet(() -> {
                    Carrito nuevoCarrito = new Carrito();
                    nuevoCarrito.setCliente(cliente);
                    return carritoRepository.save(nuevoCarrito);
                });

        DetalleCarrito detalle = detalleCarritoRepository
                .findByIdCarritoAndIdLibro(carrito.getIdCarrito(), idLibro)
                .orElseGet(DetalleCarrito::new);

        int cantidadActual = detalle.getCantidad() == null ? 0 : detalle.getCantidad();
        validarStock(idLibro, cantidadActual + cantidad);
        detalle.setIdCarrito(carrito.getIdCarrito());
        detalle.setIdLibro(idLibro);
        detalle.setCantidad(cantidadActual + cantidad);
        detalle.setCarrito(carrito);

        return detalleCarritoRepository.save(detalle);
    }

    @Transactional
    public DetalleCarrito actualizarCantidad(String idUsuario, Integer idLibro, Integer cantidad) {
        if (cantidad == null || cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }

        Carrito carrito = carritoRepository.findByClienteIdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("El usuario no tiene un carrito"));

        DetalleCarrito detalle = detalleCarritoRepository
                .findByIdCarritoAndIdLibro(carrito.getIdCarrito(), idLibro)
                .orElseThrow(() -> new IllegalArgumentException("El libro no está en el carrito"));

        validarStock(idLibro, cantidad);
        detalle.setCantidad(cantidad);
        return detalleCarritoRepository.save(detalle);
    }

    private void validarStock(Integer idLibro, int cantidadSolicitada) {
        Libro libro = libroRepository.findById(idLibro)
                .orElseThrow(() -> new IllegalArgumentException("El libro no existe"));
        if (cantidadSolicitada > libro.getStock()) {
            throw new IllegalArgumentException("No hay suficientes unidades disponibles");
        }
    }

    @Transactional
    public void eliminarLibro(String idUsuario, Integer idLibro) {
        Carrito carrito = carritoRepository.findByClienteIdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("El usuario no tiene un carrito"));

        if (detalleCarritoRepository.findByIdCarritoAndIdLibro(carrito.getIdCarrito(), idLibro).isEmpty()) {
            throw new IllegalArgumentException("El libro no está en el carrito");
        }

        detalleCarritoRepository.deleteByIdCarritoAndIdLibro(carrito.getIdCarrito(), idLibro);
    }

    @Transactional
    public void eliminarCarrito(String idUsuario) {
        Carrito carrito = carritoRepository.findByClienteIdUsuario(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("El usuario no tiene un carrito"));

        detalleCarritoRepository.deleteByIdCarrito(carrito.getIdCarrito());
        carritoRepository.delete(carrito);
    }
}