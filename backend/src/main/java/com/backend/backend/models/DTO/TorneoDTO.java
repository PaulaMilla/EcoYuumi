package com.backend.backend.models.DTO;

import com.backend.backend.models.entities.Torneo;

import java.time.LocalDate;

public class TorneoDTO {

    private Integer idTorneo;
    private String name;
    private LocalDate startDate;
    private LocalDate finishDate;
    private String status;

    public TorneoDTO() {
    }

    public TorneoDTO(Integer idTorneo, String name, LocalDate startDate,
                     LocalDate finishDate, String status) {
        this.idTorneo = idTorneo;
        this.name = name;
        this.startDate = startDate;
        this.finishDate = finishDate;
        this.status = status;
    }

    public static TorneoDTO fromEntity(Torneo torneo) {
        return new TorneoDTO(torneo.getIdTorneo(), torneo.getName(), torneo.getStartDate(),
                torneo.getFinishDate(), torneo.getStatus().name());
    }

    public Integer getIdTorneo() { return idTorneo; }
    public void setIdTorneo(Integer idTorneo) { this.idTorneo = idTorneo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getFinishDate() { return finishDate; }
    public void setFinishDate(LocalDate finishDate) { this.finishDate = finishDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
