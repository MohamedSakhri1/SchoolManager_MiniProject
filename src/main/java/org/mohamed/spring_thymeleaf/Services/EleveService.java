package org.mohamed.spring_thymeleaf.Services;

import org.mohamed.spring_thymeleaf.Entities.Cours;
import org.mohamed.spring_thymeleaf.Entities.Eleve;
import org.mohamed.spring_thymeleaf.Entities.Filiere;

import java.util.List;
import java.util.UUID;

public interface EleveService {

    Eleve create(Eleve eleve);

    Eleve getById(UUID id);

    List<Eleve> getAll();

    List<Eleve> getByIdFiliere(UUID filiereId);

    Eleve update(UUID id, Eleve eleveUpdate);

    void deleteById(UUID id);

    void attachFiliereToEleve(Eleve eleve, Filiere filiere);

    void detachFiliereFromEleve(Eleve eleve);

    void subscribeEleveToCours(Eleve eleve, Cours cours);

    void unsubscribeEleveFromCours(Eleve eleve, Cours cours);

}
