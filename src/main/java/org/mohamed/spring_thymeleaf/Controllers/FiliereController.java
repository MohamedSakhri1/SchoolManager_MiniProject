package org.mohamed.spring_thymeleaf.Controllers;

import lombok.AllArgsConstructor;
import org.mohamed.spring_thymeleaf.Entities.Filiere;
import org.mohamed.spring_thymeleaf.Services.CoursService;
import org.mohamed.spring_thymeleaf.Services.EleveService;
import org.mohamed.spring_thymeleaf.Services.FiliereService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@AllArgsConstructor
@Controller
@RequestMapping("/filieres")
public class FiliereController {

    private final FiliereService filiereService;
    private final EleveService eleveService;
    private final CoursService coursService;

    @GetMapping
    public String listFilieres(Model model) {
        model.addAttribute("filieres", filiereService.getAll());
        return "filiere/list";
    }

    @GetMapping("/new")
    public String newFiliereForm(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filiere/form";
    }

    @PostMapping("/save")
    public String saveFiliere(@ModelAttribute("filiere") Filiere filiere) {
        filiereService.create(filiere);
        return "redirect:/filieres";
    }

    @PostMapping("/update/{id}")
    public String updateFiliere(@PathVariable("id") UUID id, @ModelAttribute("filiere") Filiere filiere) {
        filiereService.update(id, filiere);
        return "redirect:/filieres";
    }

    @GetMapping("/edit/{id}")
    public String editFiliereForm(@PathVariable("id") UUID id, Model model) {

        Filiere filiere = filiereService.getById(id);
        model.addAttribute("filiere", filiere);
        return "filiere/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteFiliere(@PathVariable("id") UUID id) {
        filiereService.deleteById(id);
        return "redirect:/filieres";
    }

    @GetMapping("/{id}/eleves")
    public String listElevesByFiliere(@PathVariable("id") UUID id, Model model) {
        Filiere filiere = filiereService.getById(id);
        model.addAttribute("filiere", filiere);
        model.addAttribute("eleves", eleveService.getByIdFiliere(id));
        return "filiere/eleves";
    }

    @GetMapping("/{id}/cours")
    public String listCoursByFiliere(@PathVariable("id") UUID id, Model model) {
        Filiere filiere = filiereService.getById(id);
        model.addAttribute("filiere", filiere);
        model.addAttribute("cours", coursService.getByIdFiliere(id));
        return "filiere/cours";
    }
}
