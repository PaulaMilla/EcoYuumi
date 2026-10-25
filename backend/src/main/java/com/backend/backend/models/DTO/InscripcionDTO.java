package com.backend.backend.models.DTO;

import com.backend.backend.models.entities.Inscripcion;

import java.time.LocalDate;

public record InscripcionDTO(Integer idTorneo, Integer idEquipo, Integer seed, LocalDate registeredAt) {
    public static InscripcionDTO fromEntity(Inscripcion entity) {
        return new InscripcionDTO(entity.getTorneo().getIdTorneo(), entity.getEquipo().getIdEquipo(),
                entity.getSeed(), entity.getRegisteredAt());
    }
}
