package com.coliber.coliber_api.service.impl;

import com.coliber.coliber_api.entity.Pedido;
import com.coliber.coliber_api.repository.PedidoRepository;
import com.coliber.coliber_api.service.PedidoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class PedidoServiceImpl implements PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Override
    public List<Pedido> obtenerTodos() {
        return pedidoRepository.findAll();
    }

    @Override
    public Pedido obtenerPorId(Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    @Override
    public Pedido actualizar(Long id, Pedido pedido) {

        Pedido pedidoExistente = pedidoRepository.findById(id)
                .orElse(null);

        if (pedidoExistente != null) {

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

        return null;
    }

    @Override
    public void eliminar(Long id) {
        pedidoRepository.deleteById(id);
    }



}