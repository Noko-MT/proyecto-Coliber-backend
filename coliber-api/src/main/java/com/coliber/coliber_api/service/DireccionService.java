package com.coliber.coliber_api.service;

import com.coliber.coliber_api.model.Cliente;
import com.coliber.coliber_api.model.Direccion;
import com.coliber.coliber_api.repository.ClienteRepository;
import com.coliber.coliber_api.repository.DireccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class DireccionService {
    private final DireccionRepository direccionRepository;
    private final ClienteRepository clienteRepository;

    public DireccionService(DireccionRepository direccionRepository, ClienteRepository clienteRepository) {
        this.direccionRepository = direccionRepository;
        this.clienteRepository = clienteRepository;
    }

    public List<Direccion> listarPorCliente(String idUsuario) {
        return direccionRepository.findByClienteIdUsuario(idUsuario);
    }

    public Optional<Direccion> buscarPorId(Integer idDireccion) {
        return direccionRepository.findById(idDireccion);
    }

    public Direccion crearDireccion(String idUsuario, Direccion direccion) {
        Cliente cliente = clienteRepository.findById(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("No existe un cliente con el id: " + idUsuario));

        direccion.setCliente(cliente);
        return direccionRepository.save(direccion);
    }

    public Optional<Direccion> actualizarDireccion(Integer idDireccion, Direccion datosActualizados) {
        Optional<Direccion> existenteOpt = direccionRepository.findById(idDireccion);
        if (existenteOpt.isEmpty()) {
            return Optional.empty();
        }

        Direccion direccion = existenteOpt.get();
        direccion.setDepartamento(datosActualizados.getDepartamento());
        direccion.setCiudad(datosActualizados.getCiudad());
        direccion.setBarrio(datosActualizados.getBarrio());
        direccion.setDireccion(datosActualizados.getDireccion());
        direccion.setDetallesDireccion(datosActualizados.getDetallesDireccion());
        direccion.setCodigoPostal(datosActualizados.getCodigoPostal());

        return Optional.of(direccionRepository.save(direccion));
    }

    public boolean eliminarDireccion(Integer idDireccion) {
        if (!direccionRepository.existsById(idDireccion)) {
            return false;
        }
        direccionRepository.deleteById(idDireccion);
        return true;
    }
}
