package org.mohamed.spring_thymeleaf.ServicesImp;

import org.mohamed.spring_thymeleaf.Entities.Cours;
import org.mohamed.spring_thymeleaf.Exeptions.BusinessExeption;
import org.mohamed.spring_thymeleaf.Repositories.CoursRepository;
import org.mohamed.spring_thymeleaf.Services.CoursService;
import org.mohamed.spring_thymeleaf.Services.FiliereService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class CoursServiceImp implements CoursService {

    private final CoursRepository coursRepository;
    private final FiliereService filiereService;

    public CoursServiceImp(CoursRepository coursRepository, FiliereService filiereService) {
        this.coursRepository = coursRepository;
        this.filiereService = filiereService;
    }

    @Override
    public Cours create(Cours cours) {
        return coursRepository.save(cours);
    }

    @Override
    public Cours getById(UUID id) {
        Optional<Cours> optionalCours = coursRepository.findById(id);
        return optionalCours.orElseThrow(() -> new BusinessExeption("Cours not found with id=" + id));
    }

    @Override
    public List<Cours> getAll() {
        return coursRepository.findAll();
    }

    @Override
    public Cours updateById(UUID id, Cours coursUpdate) {
        var oldCours = getById(id);

        oldCours.setCode(coursUpdate.getCode());
        oldCours.setIntitule(coursUpdate.getIntitule());
        oldCours.setFiliere(coursUpdate.getFiliere());
        oldCours.setEleves(coursUpdate.getEleves());

        return coursRepository.save(oldCours);
    }

    @Override
    public void deleteById(UUID id) {
        var coursToDelete = getById(id);
        coursRepository.delete(coursToDelete);
    }

    @Override
    public Cours attachFiliereToCoursById(Cours cours, UUID filiereId) {
        var filiere = filiereService.getById(filiereId);
        cours.setFiliere(filiere);

        return updateById(cours.getId(), cours);
    }

    @Override
    public List<Cours> getByIdFiliere(UUID filiereId) {
        return coursRepository.findByFiliereId(filiereId);
    }
}
