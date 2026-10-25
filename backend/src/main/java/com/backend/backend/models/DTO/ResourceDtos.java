package com.backend.backend.models.DTO;

import com.backend.backend.models.enums.EstadoTorneo;
import com.backend.backend.models.enums.RolJugador;

import java.time.LocalDate;

public final class ResourceDtos {
    private ResourceDtos() {}

    public record TorneoRequest(String name, LocalDate startDate, LocalDate finishDate,
                                EstadoTorneo status) {}
    public record InscripcionRequest(Integer idEquipo, Integer seed) {}
    public record EquipoRequest(String name, String tag, String logoUrl, LocalDate dateCreation) {}
    public record MiembroRequest(String username, String email, String password,
                                 String eloPeak, Integer hs, RolJugador mainRol, boolean capitan) {}
    public record ResultadoRequest(Integer pointsA, Integer pointsB) {}
}
