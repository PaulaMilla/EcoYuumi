package com.backend.backend.services;

import com.backend.backend.models.DTO.EquipoDTO;
import com.backend.backend.models.DTO.PartidaDTO;
import com.backend.backend.models.DTO.TorneoDTO;
import com.backend.backend.models.DTO.UsuarioDTO;
import com.backend.backend.repositories.EquipoRepository;
import com.backend.backend.repositories.PartidaRepository;
import com.backend.backend.repositories.TorneoRepository;
import com.backend.backend.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class DatosService {

    private final EquipoRepository equipoRepository;
    private final PartidaRepository partidaRepository;
    private final TorneoRepository torneoRepository;
    private final UsuarioRepository usuarioRepository;

    public DatosService(EquipoRepository equipoRepository, PartidaRepository partidaRepository,
                        TorneoRepository torneoRepository, UsuarioRepository usuarioRepository) {
        this.equipoRepository = equipoRepository;
        this.partidaRepository = partidaRepository;
        this.torneoRepository = torneoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<EquipoDTO> obtenerEquipos() {
        return equipoRepository.findAll().stream().map(EquipoDTO::fromEntity).toList();
    }

    public List<PartidaDTO> obtenerPartidas() {
        return partidaRepository.findAll().stream().map(PartidaDTO::fromEntity).toList();
    }

    public List<TorneoDTO> obtenerTorneos() {
        return torneoRepository.findAll().stream().map(TorneoDTO::fromEntity).toList();
    }

    public List<UsuarioDTO> obtenerUsuarios() {
        return usuarioRepository.findAll().stream().map(UsuarioDTO::fromEntity).toList();
    }
}
