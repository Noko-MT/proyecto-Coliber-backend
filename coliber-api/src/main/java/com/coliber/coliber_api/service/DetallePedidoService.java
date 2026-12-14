package com.coliber.coliber_api.service;

import com.coliber.coliber_api.entity.DetallePedido;
import com.coliber.coliber_api.entity.Pedido;
import com.coliber.coliber_api.exception.RecursoNoEncontradoException;
import com.coliber.coliber_api.repository.DetallePedidoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class DetallePedidoService {

    private final DetallePedidoRepository detallePedidoRepository;
    private final PedidoService pedidoService;

    public DetallePedidoService(DetallePedidoRepository detallePedidoRepository,
                                PedidoService pedidoService) {
        this.detallePedidoRepository = detallePedidoRepository;
        this.pedidoService = pedidoService;
    }

    @Transactional(readOnly = true)
    public List<DetallePedido> listarPorPedido(Integer idPedido) {
        Pedido pedido = pedidoService.obtenerPorId(idPedido);
        return new ArrayList<>(pedido.getDetalles());
    }

    public DetallePedido obtenerPorId(Integer idPedido, Integer idDetalle) {
        DetallePedido detalle = detallePedidoRepository.findById(idDetalle)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Detalle no encontrado con id: " + idDetalle
                ));

        if (!detalle.getPedido().getIDPedido().equals(idPedido)) {
            throw new RecursoNoEncontradoException(
                    "El detalle " + idDetalle + " no pertenece al pedido " + idPedido
            );
        }
        return detalle;
    }

    public DetallePedido crear(Integer idPedido, DetallePedido detalle) {
        Pedido pedido = pedidoService.obtenerPorId(idPedido);
        detalle.setIDDetalle(null);
        detalle.setPedido(pedido);
        return detallePedidoRepository.save(detalle);
    }

    public void eliminar(Integer idPedido, Integer idDetalle) {
        DetallePedido detalle = obtenerPorId(idPedido, idDetalle);
        detallePedidoRepository.delete(detalle);
    }
}