package com.coliber.coliber_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "administrador")
public class Administrador {

    @Id
    @Column(name = "id_usuario", length = 128)
    private String idUsuario;

    @NotNull(message = "El cargo es obligatorio")
    @Size(max = 60, message = "El cargo no puede superar 60 caracteres")
    @Column(nullable = false, length = 60)
    private String cargo;

    @Valid
    @NotNull(message = "El usuario asociado es obligatorio")
    @MapsId
    @OneToOne(optional = false)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    public Administrador() {
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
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
