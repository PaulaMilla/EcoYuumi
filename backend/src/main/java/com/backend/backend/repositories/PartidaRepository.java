package com.backend.backend.repositories;

import com.backend.backend.models.entities.Partida;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartidaRepository extends JpaRepository<Partida, Integer> {
    java.util.List<Partida> findByTorneoIdTorneoOrderByPosicionAsc(Integer idTorneo);
}
