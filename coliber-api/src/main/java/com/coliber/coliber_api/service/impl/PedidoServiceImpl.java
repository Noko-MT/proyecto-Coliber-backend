package com.coliber.coliber_api.service.impl;

import com.coliber.coliber_api.entity.Pedido;
import com.coliber.coliber_api.exception.RecursoNoEncontradoException;
import com.coliber.coliber_api.repository.PedidoRepository;
import com.coliber.coliber_api.service.PedidoService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoServiceImpl(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public List<Pedido> obtenerTodos() {
        return pedidoRepository.findAll();
    }

    @Override
    public Pedido obtenerPorId(Integer id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Pedido no encontrado con id: " + id
                        ));
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    @Override
    public Pedido actualizar(Integer id, Pedido pedido) {

        Pedido pedidoExistente = pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Pedido no encontrado con id: " + id
                        ));

        pedidoExistente.setFechaPedido(
                pedido.getFechaPedido());

        pedidoExistente.setEstado(
                pedido.getEstado());

        pedidoExistente.setReferencia(
                pedido.getReferencia());

        pedidoExistente.setSubtotal(
                pedido.getSubtotal());

        pedidoExistente.setDescuento(
                pedido.getDescuento());

        pedidoExistente.setCostoEnvio(
                pedido.getCostoEnvio());

        pedidoExistente.setTotal(
                pedido.getTotal());

        pedidoExistente.setMetodoPago(
                pedido.getMetodoPago());

        pedidoExistente.setIdUsuario(
                pedido.getIdUsuario());

        pedidoExistente.setIdDireccion(
                pedido.getIdDireccion());

        return pedidoRepository.save(pedidoExistente);
    }

    @Override
    public void eliminar(Integer id) {
        if (!pedidoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException(
                    "Pedido no encontrado con id: " + id
            );
        }
        pedidoRepository.deleteById(id);
    }
}