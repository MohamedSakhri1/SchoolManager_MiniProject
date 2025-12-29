package org.mohamed.spring_thymeleaf.Controllers;

import lombok.AllArgsConstructor;
import org.mohamed.spring_thymeleaf.Entities.Cours;
import org.mohamed.spring_thymeleaf.Entities.Filiere;
import org.mohamed.spring_thymeleaf.Services.CoursService;
import org.mohamed.spring_thymeleaf.Services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Controller
@RequestMapping("/cours")
public class CoursController {

    private final CoursService coursService;
    private final FiliereService filiereService;

    public CoursController(CoursService coursService, FiliereService filiereService) {
        this.coursService = coursService;
        this.filiereService = filiereService;
    }

    @GetMapping
    public String listCours(Model model) {
        model.addAttribute("coursList", coursService.getAll());
        return "cours/list";
    }

    @GetMapping("/new")
    public String newCoursForm(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("filieres", filiereService.getAll());
        return "cours/form";
    }

    @PostMapping("/save")
    public String saveCours(@ModelAttribute("cours") Cours cours) {
        coursService.create(cours);
        return "redirect:/cours";
    }

    @PostMapping("/update/{id}")
    public String updateCours(@PathVariable("id") UUID id, @ModelAttribute("cours") Cours cours) {
        coursService.updateById(id, cours);
        return "redirect:/cours";
    }

    @GetMapping("/edit/{id}")
    public String editCoursForm(@PathVariable("id") UUID id, Model model) {
        Cours cours = coursService.getById(id);
        model.addAttribute("cours", cours);
        model.addAttribute("filieres", filiereService.getAll());
        return "cours/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCours(@PathVariable("id") UUID id) {
        coursService.deleteById(id);
        return "redirect:/cours";
    }

    @GetMapping("/{id}/eleves")
    public String listElevesByCours(@PathVariable("id") UUID id, Model model) {
        Cours cours = coursService.getById(id);
        model.addAttribute("cours", cours);
        model.addAttribute("eleves", cours.getEleves());
        return "cours/eleves";
    }
}
