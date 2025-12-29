package org.mohamed.spring_thymeleaf.Repositories;

import org.mohamed.spring_thymeleaf.Entities.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EleveRepository extends JpaRepository<Eleve, UUID> {
    java.util.List<Eleve> findByFiliereId(UUID filiereId);

    long countAllByFiliereId(UUID filiere_id);
}
