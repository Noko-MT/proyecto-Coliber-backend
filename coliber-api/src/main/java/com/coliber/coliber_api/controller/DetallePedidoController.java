package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.entity.DetallePedido;
import com.coliber.coliber_api.service.DetallePedidoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos/{idPedido}/detalles")
public class DetallePedidoController {

    private final DetallePedidoService detallePedidoService;

    public DetallePedidoController(DetallePedidoService detallePedidoService) {
        this.detallePedidoService = detallePedidoService;
    }

    @GetMapping
    public List<DetallePedido> listar(@PathVariable Long idPedido) {
        return detallePedidoService.listarPorPedido(idPedido);
    }

    @GetMapping("/{idDetalle}")
    public DetallePedido obtenerPorId(
            @PathVariable Long idPedido,
            @PathVariable Long idDetalle) {

        return detallePedidoService.obtenerPorId(idPedido, idDetalle);
    }

    @PostMapping
    public DetallePedido crear(
            @PathVariable Long idPedido,
            @RequestBody DetallePedido detalle) {

        return detallePedidoService.crear(idPedido, detalle);
    }

    @DeleteMapping("/{idDetalle}")
    public void eliminar(
            @PathVariable Long idPedido,
            @PathVariable Long idDetalle) {

        detallePedidoService.eliminar(idPedido, idDetalle);
    }
}