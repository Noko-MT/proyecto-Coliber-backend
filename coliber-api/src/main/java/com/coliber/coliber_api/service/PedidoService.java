package com.coliber.coliber_api.service;

import com.coliber.coliber_api.entity.Pedido;

import java.util.List;

public interface PedidoService {

    List<Pedido> obtenerTodos();

    Pedido obtenerPorId(Long id);

    Pedido guardar(Pedido pedido);

    Pedido actualizar(Long id, Pedido pedido);

    void eliminar(Long id);

}