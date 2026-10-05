package com.backend.backend.models.DTO;

import com.backend.backend.models.entities.Partida;

public class PartidaDTO {

    private Integer idMatch;
    private Integer idTorneo;
    private Integer idEquipoA;
    private Integer idEquipoB;
    private String map;
    private Integer pointsA;
    private Integer pointsB;
    private String status;
    private String bracketRound;

    public PartidaDTO() {
    }

    public PartidaDTO(Integer idMatch, Integer idTorneo, Integer idEquipoA, Integer idEquipoB,
                      String map, Integer pointsA, Integer pointsB, String status, String bracketRound) {
        this.idMatch = idMatch;
        this.idTorneo = idTorneo;
        this.idEquipoA = idEquipoA;
        this.idEquipoB = idEquipoB;
        this.map = map;
        this.pointsA = pointsA;
        this.pointsB = pointsB;
        this.status = status;
        this.bracketRound = bracketRound;
    }

    public static PartidaDTO fromEntity(Partida partida) {
        Integer idTorneo = partida.getTorneo() == null ? null : partida.getTorneo().getIdTorneo();
        Integer idEquipoA = partida.getEquipoA() == null ? null : partida.getEquipoA().getIdEquipo();
        Integer idEquipoB = partida.getEquipoB() == null ? null : partida.getEquipoB().getIdEquipo();
        return new PartidaDTO(partida.getIdMatch(), idTorneo, idEquipoA, idEquipoB, partida.getMap(),
                partida.getPointsA(), partida.getPointsB(), partida.getStatus(), partida.getBracketRound());
    }

    public Integer getIdMatch() { return idMatch; }
    public void setIdMatch(Integer idMatch) { this.idMatch = idMatch; }
    public Integer getIdTorneo() { return idTorneo; }
    public void setIdTorneo(Integer idTorneo) { this.idTorneo = idTorneo; }
    public Integer getIdEquipoA() { return idEquipoA; }
    public void setIdEquipoA(Integer idEquipoA) { this.idEquipoA = idEquipoA; }
    public Integer getIdEquipoB() { return idEquipoB; }
    public void setIdEquipoB(Integer idEquipoB) { this.idEquipoB = idEquipoB; }
    public String getMap() { return map; }
    public void setMap(String map) { this.map = map; }
    public Integer getPointsA() { return pointsA; }
    public void setPointsA(Integer pointsA) { this.pointsA = pointsA; }
    public Integer getPointsB() { return pointsB; }
    public void setPointsB(Integer pointsB) { this.pointsB = pointsB; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getBracketRound() { return bracketRound; }
    public void setBracketRound(String bracketRound) { this.bracketRound = bracketRound; }
}
