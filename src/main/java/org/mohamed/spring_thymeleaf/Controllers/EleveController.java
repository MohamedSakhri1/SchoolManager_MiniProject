package org.mohamed.spring_thymeleaf.Controllers;

import lombok.AllArgsConstructor;
import org.mohamed.spring_thymeleaf.Entities.Eleve;
import org.mohamed.spring_thymeleaf.Services.CoursService;
import org.mohamed.spring_thymeleaf.Services.EleveService;
import org.mohamed.spring_thymeleaf.Services.FiliereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;

@AllArgsConstructor
@Controller
@RequestMapping("/eleves")
public class EleveController {

    private final EleveService eleveService;
    private final FiliereService filiereService;
    private final CoursService coursService;

    @GetMapping
    public String listEleves(Model model) {
        model.addAttribute("eleves", eleveService.getAll());
        return "eleve/list";
    }

    @GetMapping("/new")
    public String newEleveForm(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.getAll());
        model.addAttribute("allCours", new ArrayList<>());
        return "eleve/form";
    }

    @PostMapping("/save")
    public String saveEleve(@ModelAttribute("eleve") Eleve eleve) {
        // Validation could be added here
        eleveService.create(eleve);
        return "redirect:/eleves";
    }

    @PostMapping("/update/{id}")
    public String updateEleve(@PathVariable("id") UUID id, @ModelAttribute("eleve") Eleve eleve) {
        eleveService.update(id, eleve);
        return "redirect:/eleves";
    }

    @GetMapping("/edit/{id}")
    public String editEleveForm(@PathVariable("id") UUID id, Model model) {
        Eleve eleve = eleveService.getById(id);
        model.addAttribute("eleve", eleve);
        model.addAttribute("filieres", filiereService.getAll());
        if (eleve.getFiliere() != null) {
            model.addAttribute("allCours", coursService.getByIdFiliere(eleve.getFiliere().getId()));
        } else {
            model.addAttribute("allCours", Collections.emptyList());
        }
        return "eleve/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteEleve(@PathVariable("id") UUID id) {
        eleveService.deleteById(id);
        return "redirect:/eleves";
    }

    @GetMapping("/{id}")
    public String detailEleve(@PathVariable("id") UUID id, Model model) {
        Eleve eleve = eleveService.getById(id);
        model.addAttribute("eleve", eleve);
        return "eleve/detail";
    }
}
