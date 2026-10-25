package com.backend.backend.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class InscripcionId implements Serializable {

    @Column(name = "id_torneo")
    private Integer idTorneo;

    @Column(name = "id_equipo")
    private Integer idEquipo;

    protected InscripcionId() {
    }

    public InscripcionId(Integer idTorneo, Integer idEquipo) {
        this.idTorneo = idTorneo;
        this.idEquipo = idEquipo;
    }

    public Integer getIdTorneo() {
        return idTorneo;
    }

    public Integer getIdEquipo() {
        return idEquipo;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (!(object instanceof InscripcionId other)) return false;
        return Objects.equals(idTorneo, other.idTorneo)
                && Objects.equals(idEquipo, other.idEquipo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTorneo, idEquipo);
    }
}
