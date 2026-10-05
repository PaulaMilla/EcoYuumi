package com.backend.backend.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "partida")
public class Partida {

    @Id
    @Column(name = "id_match")
    private Integer idMatch;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_torneo")
    private Torneo torneo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_equipo_a")
    private Equipo equipoA;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_equipo_b")
    private Equipo equipoB;

    @Column(name = "map", length = 20)
    private String map;

    @Column(name = "points_a")
    private Integer pointsA;

    @Column(name = "points_b")
    private Integer pointsB;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "bracket_round", length = 20)
    private String bracketRound;

    protected Partida() {
    }

    public Partida(Torneo torneo, Equipo equipoA, Equipo equipoB, String map,
                   Integer pointsA, Integer pointsB, String status, String bracketRound) {
        this.torneo = torneo;
        this.equipoA = equipoA;
        this.equipoB = equipoB;
        this.map = map;
        this.pointsA = pointsA;
        this.pointsB = pointsB;
        this.status = status;
        this.bracketRound = bracketRound;
    }

    public Integer getIdMatch() {
        return idMatch;
    }

    public void setIdMatch(Integer idMatch) {
        this.idMatch = idMatch;
    }

    public Torneo getTorneo() {
        return torneo;
    }

    public void setTorneo(Torneo torneo) {
        this.torneo = torneo;
    }

    public Equipo getEquipoA() {
        return equipoA;
    }

    public void setEquipoA(Equipo equipoA) {
        this.equipoA = equipoA;
    }

    public Equipo getEquipoB() {
        return equipoB;
    }

    public void setEquipoB(Equipo equipoB) {
        this.equipoB = equipoB;
    }

    public String getMap() {
        return map;
    }

    public void setMap(String map) {
        this.map = map;
    }

    public Integer getPointsA() {
        return pointsA;
    }

    public void setPointsA(Integer pointsA) {
        this.pointsA = pointsA;
    }

    public Integer getPointsB() {
        return pointsB;
    }

    public void setPointsB(Integer pointsB) {
        this.pointsB = pointsB;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBracketRound() {
        return bracketRound;
    }

    public void setBracketRound(String bracketRound) {
        this.bracketRound = bracketRound;
    }
}
