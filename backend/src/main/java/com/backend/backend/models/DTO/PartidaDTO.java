package com.backend.backend.models.DTO;

import com.backend.backend.models.entities.Partida;

public class PartidaDTO {

    private Integer idMatch;
    private Integer idTorneo;
    private Integer idEquipoA;
    private Integer idEquipoB;
    private Integer idGanador;
    private Integer idSiguientePartida;
    private Integer posicion;
    private String map;
    private Integer pointsA;
    private Integer pointsB;
    private String status;
    private String bracketRound;

    public PartidaDTO() {
    }

    public PartidaDTO(Integer idMatch, Integer idTorneo, Integer idEquipoA, Integer idEquipoB,
                      Integer idGanador, Integer idSiguientePartida, Integer posicion,
                      String map, Integer pointsA, Integer pointsB, String status, String bracketRound) {
        this.idMatch = idMatch;
        this.idTorneo = idTorneo;
        this.idEquipoA = idEquipoA;
        this.idEquipoB = idEquipoB;
        this.idGanador = idGanador;
        this.idSiguientePartida = idSiguientePartida;
        this.posicion = posicion;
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
        Integer idGanador = partida.getGanador() == null ? null : partida.getGanador().getIdEquipo();
        Integer idSiguientePartida = partida.getSiguientePartida() == null
                ? null : partida.getSiguientePartida().getIdMatch();
        return new PartidaDTO(partida.getIdMatch(), idTorneo, idEquipoA, idEquipoB, idGanador,
                idSiguientePartida, partida.getPosicion(), partida.getMap(),
                partida.getPointsA(), partida.getPointsB(), partida.getStatus().name(), partida.getBracketRound());
    }

    public Integer getIdMatch() { return idMatch; }
    public void setIdMatch(Integer idMatch) { this.idMatch = idMatch; }
    public Integer getIdTorneo() { return idTorneo; }
    public void setIdTorneo(Integer idTorneo) { this.idTorneo = idTorneo; }
    public Integer getIdEquipoA() { return idEquipoA; }
    public void setIdEquipoA(Integer idEquipoA) { this.idEquipoA = idEquipoA; }
    public Integer getIdEquipoB() { return idEquipoB; }
    public void setIdEquipoB(Integer idEquipoB) { this.idEquipoB = idEquipoB; }
    public Integer getIdGanador() { return idGanador; }
    public void setIdGanador(Integer idGanador) { this.idGanador = idGanador; }
    public Integer getIdSiguientePartida() { return idSiguientePartida; }
    public void setIdSiguientePartida(Integer idSiguientePartida) { this.idSiguientePartida = idSiguientePartida; }
    public Integer getPosicion() { return posicion; }
    public void setPosicion(Integer posicion) { this.posicion = posicion; }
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
