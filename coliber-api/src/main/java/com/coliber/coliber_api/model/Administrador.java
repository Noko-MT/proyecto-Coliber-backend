package com.coliber.coliber_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "administrador")
public class Administrador {

    @Id
    private Long idUsuario;

    @Size(max = 100, message = "El cargo no puede superar 100 caracteres")
    private String cargo;

    @Valid
    @NotNull(message = "El usuario asociado es obligatorio")
    @MapsId
    @OneToOne(optional = false)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    public Administrador() {
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
