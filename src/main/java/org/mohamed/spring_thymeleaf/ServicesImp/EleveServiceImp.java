package org.mohamed.spring_thymeleaf.ServicesImp;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.mohamed.spring_thymeleaf.Entities.Cours;
import org.mohamed.spring_thymeleaf.Entities.DossierAdministratif;
import org.mohamed.spring_thymeleaf.Entities.Eleve;
import org.mohamed.spring_thymeleaf.Entities.Filiere;
import org.mohamed.spring_thymeleaf.Exeptions.BusinessExeption;
import org.mohamed.spring_thymeleaf.Repositories.EleveRepository;
import org.mohamed.spring_thymeleaf.Services.EleveService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@AllArgsConstructor
public class EleveServiceImp implements EleveService {

    private final EleveRepository eleveRepository;

    @Override
    public Eleve create(Eleve eleve) {
        if (eleve.getDossierAdministratif() == null) {
            var dossierAdministratif = DossierAdministratif.builder()
                    .numeroInscription(
                            eleve.getFiliere().getCode()
                                    + "-" + LocalDateTime.now().getYear()
                                    + "-" + (eleveRepository.countAllByFiliereId(eleve.getFiliere().getId()) + 1))
                    .dateCreation(LocalDateTime.now())
                    .build();

            eleve.setDossierAdministratif(dossierAdministratif);
        }
        return eleveRepository.save(eleve);
    }

    @Override
    public Eleve getById(UUID id) {
        Optional<Eleve> optionalEleve = eleveRepository.findById(id);
        return optionalEleve.orElseThrow(() -> new BusinessExeption("Eleve not found with id=" + id));
    }

    @Override
    public List<Eleve> getAll() {
        return eleveRepository.findAll();
    }

    @Override
    public List<Eleve> getByIdFiliere(UUID filiereId) {
        return eleveRepository.findByFiliereId(filiereId);
    }

    @Override
    public Eleve update(UUID id, Eleve eleveUpdate) {
        var eleveToUpdate = getById(id);

        eleveToUpdate.setNom(eleveUpdate.getNom());
        eleveToUpdate.setPrenom(eleveUpdate.getPrenom());
        eleveToUpdate.setFiliere(eleveUpdate.getFiliere());
        eleveToUpdate.setCoursList(eleveUpdate.getCoursList());

        if (eleveUpdate.getDossierAdministratif() != null) {
            eleveToUpdate.setDossierAdministratif(eleveUpdate.getDossierAdministratif());
        }

        return eleveRepository.save(eleveToUpdate);
    }

    @Override
    public void deleteById(UUID id) {
        var eleveToDelete = getById(id);
        eleveRepository.delete(eleveToDelete);
    }

    @Override
    public void attachFiliereToEleve(Eleve eleve, Filiere filiere) {
        eleve.setFiliere(filiere);
        eleveRepository.save(eleve);
    }

    @Override
    public void detachFiliereFromEleve(Eleve eleve) {
        eleve.setFiliere(null);
        eleveRepository.save(eleve);
    }

    @Override
    public void subscribeEleveToCours(Eleve eleve, Cours cours) {
        eleve.getCoursList().add(cours);
        eleveRepository.save(eleve);
    }

    @Override
    public void unsubscribeEleveFromCours(Eleve eleve, Cours cours) {
        eleve.getCoursList().remove(cours);
        eleveRepository.save(eleve);
    }
}
