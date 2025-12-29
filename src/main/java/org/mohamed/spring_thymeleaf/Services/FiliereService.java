package org.mohamed.spring_thymeleaf.Services;

import org.mohamed.spring_thymeleaf.Entities.Cours;
import org.mohamed.spring_thymeleaf.Entities.Eleve;
import org.mohamed.spring_thymeleaf.Entities.Filiere;

import java.util.List;
import java.util.UUID;

public interface FiliereService {

    Filiere create(Filiere filiere);
    Filiere getById(UUID id);
    List<Filiere> getAll();
    Filiere update(UUID id, Filiere filiere);
    void deleteById(UUID id);

    void addEleveToFiliere(Filiere filiere, Eleve eleve);
    void removeEleveFromFiliere(Filiere filiere, Eleve eleve);
    void addCoursToFiliere(Filiere filiere, Cours cours);
    void removeCoursFromFiliere(Filiere filiere, Cours cours);
}
