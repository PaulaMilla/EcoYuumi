package com.backend.backend.services;

import com.backend.backend.models.DTO.PartidaDTO;
import com.backend.backend.models.DTO.TorneoDTO;
import com.backend.backend.models.DTO.InscripcionDTO;
import com.backend.backend.models.DTO.ResourceDtos.InscripcionRequest;
import com.backend.backend.models.DTO.ResourceDtos.TorneoRequest;
import com.backend.backend.models.entities.*;
import com.backend.backend.models.enums.EstadoPartida;
import com.backend.backend.repositories.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class TorneoService {
    private final TorneoRepository torneos;
    private final EquipoRepository equipos;
    private final PartidaRepository partidas;
    private final InscripcionRepository inscripciones;
    private final UsuarioRepository usuarios;

    public TorneoService(TorneoRepository torneos, EquipoRepository equipos,
                         PartidaRepository partidas, InscripcionRepository inscripciones,
                         UsuarioRepository usuarios) {
        this.torneos = torneos;
        this.equipos = equipos;
        this.partidas = partidas;
        this.inscripciones = inscripciones;
        this.usuarios = usuarios;
    }

    public List<TorneoDTO> findAll() {
        return torneos.findAll().stream().map(TorneoDTO::fromEntity).toList();
    }

    public Torneo find(Integer id) {
        return torneos.findById(id).orElseThrow(() -> notFound("Torneo no encontrado"));
    }

    public TorneoDTO create(TorneoRequest request) {
        Torneo torneo = new Torneo(request.name(), request.startDate(), request.finishDate(), request.status());
        return TorneoDTO.fromEntity(torneos.save(torneo));
    }

    @Transactional
    public InscripcionDTO register(Integer idTorneo, InscripcionRequest request, String email) {
        Torneo torneo = find(idTorneo);
        Equipo equipo = equipos.findById(request.idEquipo())
                .orElseThrow(() -> notFound("Equipo no encontrado"));
        Usuario captain = usuarios.findByEmail(email).orElseThrow(() -> notFound("Usuario no encontrado"));
        if (!captain.isCapitan() || captain.getEquipo() == null
                || !captain.getEquipo().getIdEquipo().equals(equipo.getIdEquipo())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "Solo el capitán del equipo puede inscribirlo");
        }
        InscripcionId key = new InscripcionId(idTorneo, request.idEquipo());
        if (inscripciones.existsById(key)) throw conflict("El equipo ya está inscrito");
        if (inscripciones.findByTorneoIdTorneoOrderBySeedAsc(idTorneo).stream()
                .anyMatch(item -> item.getSeed().equals(request.seed()))) {
            throw conflict("El seed ya está ocupado");
        }
        return InscripcionDTO.fromEntity(inscripciones.save(
                new Inscripcion(torneo, equipo, request.seed(), LocalDate.now())));
    }

    @Transactional
    public List<PartidaDTO> generateBracket(Integer idTorneo) {
        Torneo torneo = find(idTorneo);
        if (!partidas.findByTorneoIdTorneoOrderByPosicionAsc(idTorneo).isEmpty()) {
            throw conflict("El bracket ya fue generado");
        }
        List<Inscripcion> registered = inscripciones.findByTorneoIdTorneoOrderBySeedAsc(idTorneo);
        if (registered.size() < 2) throw conflict("Se necesitan al menos dos equipos");
        List<Partida> created = new ArrayList<>();
        for (int i = 0; i < registered.size() - 1; i += 2) {
            Equipo a = registered.get(i).getEquipo();
            Equipo b = registered.get(i + 1).getEquipo();
            created.add(new Partida(torneo, a, b, null, 0, 0, EstadoPartida.PROGRAMADA,
                    "Ronda 1", (i / 2) + 1));
        }
        if (registered.size() % 2 == 1) {
            created.add(new Partida(torneo, registered.get(registered.size() - 1).getEquipo(),
                    null, null, 0, 0, EstadoPartida.PROGRAMADA, "Ronda 1", created.size() + 1));
        }
        return partidas.saveAll(created).stream().map(PartidaDTO::fromEntity).toList();
    }

    public List<PartidaDTO> matches(Integer idTorneo) {
        find(idTorneo);
        return partidas.findByTorneoIdTorneoOrderByPosicionAsc(idTorneo).stream()
                .map(PartidaDTO::fromEntity).toList();
    }

    private ResponseStatusException notFound(String message) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, message);
    }
    private ResponseStatusException conflict(String message) {
        return new ResponseStatusException(HttpStatus.CONFLICT, message);
    }
}
