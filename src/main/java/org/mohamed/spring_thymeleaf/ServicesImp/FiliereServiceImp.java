package org.mohamed.spring_thymeleaf.ServicesImp;

import lombok.AllArgsConstructor;
import org.mohamed.spring_thymeleaf.Entities.Cours;
import org.mohamed.spring_thymeleaf.Entities.Eleve;
import org.mohamed.spring_thymeleaf.Entities.Filiere;
import org.mohamed.spring_thymeleaf.Exeptions.BusinessExeption;
import org.mohamed.spring_thymeleaf.Repositories.FiliereRepository;
import org.mohamed.spring_thymeleaf.Services.FiliereService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class FiliereServiceImp implements FiliereService {

    private final FiliereRepository filiereRepository;

    @Override
    public Filiere create(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    @Override
    public Filiere getById(UUID id) {
        Optional<Filiere> optionalFiliere = filiereRepository.findById(id);
        return optionalFiliere.orElseThrow(() -> new BusinessExeption("Filiere not found with id=" + id));
    }

    @Override
    public List<Filiere> getAll() {
        return filiereRepository.findAll();
    }

    @Override
    public Filiere update(UUID id, Filiere filiere) {
        var oldFiliere = getById(id);

        oldFiliere.setCode(filiere.getCode());
        oldFiliere.setNom(filiere.getNom());
        oldFiliere.setEleves(filiere.getEleves());
        oldFiliere.setCoursList(filiere.getCoursList());

        return  filiereRepository.save(oldFiliere);
    }

    @Override
    public void deleteById(UUID id) {
        Filiere filiereToDelete = getById(id);
        filiereRepository.delete(filiereToDelete);
    }

    @Override
    public void addEleveToFiliere(Filiere filiere, Eleve eleve) {
        filiere.getEleves().add(eleve);
        filiereRepository.save(filiere);
    }

    @Override
    public void removeEleveFromFiliere(Filiere filiere, Eleve eleve) {
        filiere.getEleves().remove(eleve);
        filiereRepository.save(filiere);
    }

    @Override
    public void addCoursToFiliere(Filiere filiere, Cours cours) {
        filiere.getCoursList().add(cours);
        filiereRepository.save(filiere);
    }

    @Override
    public void removeCoursFromFiliere(Filiere filiere, Cours cours) {
        filiere.getCoursList().remove(cours);
        filiereRepository.save(filiere);
    }


}
