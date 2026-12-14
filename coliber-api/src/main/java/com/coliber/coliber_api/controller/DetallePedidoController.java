package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.entity.DetallePedido;
import com.coliber.coliber_api.entity.Pedido;
import com.coliber.coliber_api.service.DetallePedidoService;
import com.coliber.coliber_api.service.PedidoService;
import com.coliber.coliber_api.service.SeguridadService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos/{idPedido}/detalles")
public class DetallePedidoController {

    private final DetallePedidoService detallePedidoService;
    private final PedidoService pedidoService;
    private final SeguridadService seguridadService;

    public DetallePedidoController(DetallePedidoService detallePedidoService,
                                   PedidoService pedidoService,
                                   SeguridadService seguridadService) {
        this.detallePedidoService = detallePedidoService;
        this.pedidoService = pedidoService;
        this.seguridadService = seguridadService;
    }

    private void verificarDuenoDelPedido(Integer idPedido) {
        Pedido pedido = pedidoService.obtenerPorId(idPedido);
        seguridadService.verificarPropietario(pedido.getIdUsuario());
    }

    @GetMapping
    public List<DetallePedido> listar(@PathVariable Integer idPedido) {
        verificarDuenoDelPedido(idPedido);
        return detallePedidoService.listarPorPedido(idPedido);
    }

    @GetMapping("/{idDetalle}")
    public DetallePedido obtenerPorId(
            @PathVariable Integer idPedido,
            @PathVariable Integer idDetalle) {

        verificarDuenoDelPedido(idPedido);
        return detallePedidoService.obtenerPorId(idPedido, idDetalle);
    }

    @PostMapping
    public DetallePedido crear(
            @PathVariable Integer idPedido,
            @Valid @RequestBody DetallePedido detalle) {

        verificarDuenoDelPedido(idPedido);
        return detallePedidoService.crear(idPedido, detalle);
    }

    @DeleteMapping("/{idDetalle}")
    public void eliminar(
            @PathVariable Integer idPedido,
            @PathVariable Integer idDetalle) {

        verificarDuenoDelPedido(idPedido);
        detallePedidoService.eliminar(idPedido, idDetalle);
    }
}
