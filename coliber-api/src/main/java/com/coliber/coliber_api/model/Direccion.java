package com.coliber.coliber_api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "direccion")
public class Direccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_direccion")
    private Integer idDireccion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    @JsonIgnore
    private Cliente cliente;

    @NotBlank(message = "El departamento es obligatorio")
    @Size(max = 80, message = "El departamento no puede superar 80 caracteres")
    @Column(nullable = false, length = 80)
    private String departamento;

    @NotBlank(message = "La ciudad es obligatoria")
    @Size(max = 80, message = "La ciudad no puede superar 80 caracteres")
    @Column(nullable = false, length = 80)
    private String ciudad;

    @Size(max = 80, message = "El barrio no puede superar 80 caracteres")
    @Column(length = 80)
    private String barrio;

    @NotBlank(message = "La dirección es obligatoria")
    @Size(max = 150, message = "La dirección no puede superar 150 caracteres")
    @Column(nullable = false, length = 150)
    private String direccion;

    @Size(max = 150, message = "Los detalles no pueden superar 150 caracteres")
    @Column(name = "detalles_direccion", length = 150)
    private String detallesDireccion;

    @Size(max = 20, message = "El código postal no puede superar 20 caracteres")
    @Column(name = "codigo_postal", length = 20)
    private String codigoPostal;

    public Direccion() {
    }

    public Integer getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(Integer idDireccion) {
        this.idDireccion = idDireccion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getBarrio() {
        return barrio;
    }

    public void setBarrio(String barrio) {
        this.barrio = barrio;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getDetallesDireccion() {
        return detallesDireccion;
    }

    public void setDetallesDireccion(String detallesDireccion) {
        this.detallesDireccion = detallesDireccion;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

}

