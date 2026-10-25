package com.backend.backend.repositories;

import com.backend.backend.models.entities.Inscripcion;
import com.backend.backend.models.entities.InscripcionId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InscripcionRepository extends JpaRepository<Inscripcion, InscripcionId> {
    java.util.List<Inscripcion> findByTorneoIdTorneoOrderBySeedAsc(Integer idTorneo);
}
