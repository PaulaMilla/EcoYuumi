package com.backend.backend.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "equipo")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_equipo")
    private Integer idEquipo;

    @Column(name = "name", length = 20)
    private String name;

    @Column(name = "tag", length = 5)
    private String tag;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(name = "date_creation")
    private LocalDate dateCreation;

    @OneToMany(mappedBy = "equipo")
    private List<Usuario> usuarios = new ArrayList<>();

    @OneToMany(mappedBy = "equipoA")
    private List<Partida> partidasComoEquipoA = new ArrayList<>();

    @OneToMany(mappedBy = "equipoB")
    private List<Partida> partidasComoEquipoB = new ArrayList<>();

    protected Equipo() {
    }

    public Equipo(String name, String tag, String logoUrl, LocalDate dateCreation) {
        this.name = name;
        this.tag = tag;
        this.logoUrl = logoUrl;
        this.dateCreation = dateCreation;
    }

    public Integer getIdEquipo() {
        return idEquipo;
    }

    public void setIdEquipo(Integer idEquipo) {
        this.idEquipo = idEquipo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public List<Partida> getPartidasComoEquipoA() {
        return partidasComoEquipoA;
    }

    public void setPartidasComoEquipoA(List<Partida> partidasComoEquipoA) {
        this.partidasComoEquipoA = partidasComoEquipoA;
    }

    public List<Partida> getPartidasComoEquipoB() {
        return partidasComoEquipoB;
    }

    public void setPartidasComoEquipoB(List<Partida> partidasComoEquipoB) {
        this.partidasComoEquipoB = partidasComoEquipoB;
    }
}
