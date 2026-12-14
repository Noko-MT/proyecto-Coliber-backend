package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.entity.Pedido;
import com.coliber.coliber_api.service.PedidoService;
import com.coliber.coliber_api.service.SeguridadService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private SeguridadService seguridadService;

    @GetMapping
    public List<Pedido> obtenerTodos() {
        return pedidoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Pedido obtenerPorId(@PathVariable Integer id) {
        Pedido pedido = pedidoService.obtenerPorId(id);
        seguridadService.verificarPropietario(pedido.getIdUsuario());
        return pedido;
    }

    @PostMapping
    public Pedido guardar(@Valid @RequestBody Pedido pedido) {
        seguridadService.verificarPropietario(pedido.getIdUsuario());
        return pedidoService.guardar(pedido);
    }

    @PutMapping("/{id}")
    public Pedido actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody Pedido pedido) {

        Pedido existente = pedidoService.obtenerPorId(id);
        seguridadService.verificarPropietario(existente.getIdUsuario());
        seguridadService.verificarPropietario(pedido.getIdUsuario());
        return pedidoService.actualizar(id, pedido);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        Pedido existente = pedidoService.obtenerPorId(id);
        seguridadService.verificarPropietario(existente.getIdUsuario());
        pedidoService.eliminar(id);
    }
}
