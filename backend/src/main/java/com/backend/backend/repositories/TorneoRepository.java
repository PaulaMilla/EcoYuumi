package com.backend.backend.repositories;

import com.backend.backend.models.entities.Torneo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TorneoRepository extends JpaRepository<Torneo, Integer> {
}
