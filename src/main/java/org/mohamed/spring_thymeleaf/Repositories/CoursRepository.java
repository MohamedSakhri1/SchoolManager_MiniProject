package org.mohamed.spring_thymeleaf.Repositories;

import org.mohamed.spring_thymeleaf.Entities.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface CoursRepository extends JpaRepository<Cours, UUID> {
    List<Cours> findByFiliereId(UUID filiereId);
}
