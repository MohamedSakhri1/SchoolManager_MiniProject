package org.mohamed.spring_thymeleaf.Services;

import org.mohamed.spring_thymeleaf.Entities.Cours;

import java.util.List;
import java.util.UUID;

public interface CoursService {

    Cours create(Cours cours);

    Cours getById(UUID id);

    List<Cours> getAll();

    Cours updateById(UUID id, Cours coursUpdate);

    void deleteById(UUID id);

    Cours attachFiliereToCoursById(Cours cours, UUID filiereId);

    List<Cours> getByIdFiliere(UUID filiereId);
}
