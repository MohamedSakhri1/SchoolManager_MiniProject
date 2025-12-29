package org.mohamed.spring_thymeleaf.Controllers;

import lombok.AllArgsConstructor;
import org.mohamed.spring_thymeleaf.Dtos.CoursDto;
import org.mohamed.spring_thymeleaf.Entities.Cours;
import org.mohamed.spring_thymeleaf.Services.CoursService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cours")
@AllArgsConstructor
public class ApiCoursController {

    private final CoursService coursService;

    @GetMapping("/by-filiere/{filiereId}")
    public List<CoursDto> getCoursByFiliere(@PathVariable UUID filiereId) {
        return coursService.getByIdFiliere(filiereId).stream()
                .map(c -> new CoursDto(c.getId(), c.getIntitule(), c.getCode()))
                .toList();
    }


}
