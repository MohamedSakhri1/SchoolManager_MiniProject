package org.mohamed.spring_thymeleaf.Repositories;

import org.mohamed.spring_thymeleaf.Entities.DossierAdministratif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface DossierAdministratifRepository extends JpaRepository<DossierAdministratif, UUID> {
}
