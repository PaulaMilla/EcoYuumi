package com.backend.backend.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @Column(name = "id_user")
    private Integer idUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

    @Column(name = "username", length = 20)
    private String username;

    @Column(name = "email", length = 50)
    private String email;

    @Column(name = "password", length = 20)
    private String password;

    @Column(name = "elo_peak", length = 20)
    private String eloPeak;

    @Column(name = "hs")
    private Integer hs;

    @Column(name = "main_rol", length = 20)
    private String mainRol;

    protected Usuario() {
    }

    public Usuario(Equipo equipo, String username, String email, String password,
                   String eloPeak, Integer hs, String mainRol) {
        this.equipo = equipo;
        this.username = username;
        this.email = email;
        this.password = password;
        this.eloPeak = eloPeak;
        this.hs = hs;
        this.mainRol = mainRol;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEloPeak() {
        return eloPeak;
    }

    public void setEloPeak(String eloPeak) {
        this.eloPeak = eloPeak;
    }

    public Integer getHs() {
        return hs;
    }

    public void setHs(Integer hs) {
        this.hs = hs;
    }

    public String getMainRol() {
        return mainRol;
    }

    public void setMainRol(String mainRol) {
        this.mainRol = mainRol;
    }
}
