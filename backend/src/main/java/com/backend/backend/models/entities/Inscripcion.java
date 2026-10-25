package com.backend.backend.models.entities;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import java.time.LocalDate;

@Entity
@Table(name = "inscripcion")
public class Inscripcion {

    @EmbeddedId
    private InscripcionId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("idTorneo")
    @JoinColumn(name = "id_torneo")
    private Torneo torneo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("idEquipo")
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

    @Column(name = "seed", nullable = false)
    private Integer seed;

    @Column(name = "registered_at", nullable = false)
    private LocalDate registeredAt;

    protected Inscripcion() {
    }

    public Inscripcion(Torneo torneo, Equipo equipo, Integer seed, LocalDate registeredAt) {
        this.torneo = torneo;
        this.equipo = equipo;
        this.id = new InscripcionId(torneo.getIdTorneo(), equipo.getIdEquipo());
        this.seed = seed;
        this.registeredAt = registeredAt;
    }

    public InscripcionId getId() { return id; }
    public Torneo getTorneo() { return torneo; }
    public Equipo getEquipo() { return equipo; }
    public Integer getSeed() { return seed; }
    public void setSeed(Integer seed) { this.seed = seed; }
    public LocalDate getRegisteredAt() { return registeredAt; }
    public void setRegisteredAt(LocalDate registeredAt) { this.registeredAt = registeredAt; }
}
