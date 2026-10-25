package com.backend.backend.services;

import com.backend.backend.models.DTO.PartidaDTO;
import com.backend.backend.models.DTO.ResourceDtos.ResultadoRequest;
import com.backend.backend.models.entities.Partida;
import com.backend.backend.models.enums.EstadoPartida;
import com.backend.backend.repositories.PartidaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PartidaService {
    private final PartidaRepository partidas;

    public PartidaService(PartidaRepository partidas) {
        this.partidas = partidas;
    }

    @Transactional
    public PartidaDTO registerResult(Integer id, ResultadoRequest request) {
        if (request.pointsA() == null || request.pointsB() == null
                || request.pointsA() < 0 || request.pointsB() < 0
                || request.pointsA().equals(request.pointsB())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El resultado debe ser válido y tener un ganador");
        }
        Partida match = partidas.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Partida no encontrada"));
        match.setPointsA(request.pointsA());
        match.setPointsB(request.pointsB());
        match.setGanador(request.pointsA() > request.pointsB() ? match.getEquipoA() : match.getEquipoB());
        match.setStatus(EstadoPartida.FINALIZADO);
        Partida next = match.getSiguientePartida();
        if (next != null) {
            if (next.getEquipoA() == null) next.setEquipoA(match.getGanador());
            else if (next.getEquipoB() == null) next.setEquipoB(match.getGanador());
            partidas.save(next);
        }
        return PartidaDTO.fromEntity(partidas.save(match));
    }
}
