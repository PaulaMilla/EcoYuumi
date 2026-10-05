package com.backend.backend.models.DTO;

import com.backend.backend.models.entities.Equipo;

import java.time.LocalDate;

public class EquipoDTO {

    private Integer idEquipo;
    private String name;
    private String tag;
    private String logoUrl;
    private LocalDate dateCreation;

    public EquipoDTO() {
    }

    public EquipoDTO(Integer idEquipo, String name, String tag, String logoUrl, LocalDate dateCreation) {
        this.idEquipo = idEquipo;
        this.name = name;
        this.tag = tag;
        this.logoUrl = logoUrl;
        this.dateCreation = dateCreation;
    }

    public static EquipoDTO fromEntity(Equipo equipo) {
        return new EquipoDTO(equipo.getIdEquipo(), equipo.getName(), equipo.getTag(),
                equipo.getLogoUrl(), equipo.getDateCreation());
    }

    public Integer getIdEquipo() { return idEquipo; }
    public void setIdEquipo(Integer idEquipo) { this.idEquipo = idEquipo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }
    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }
    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }
}
