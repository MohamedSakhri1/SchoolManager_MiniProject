package org.mohamed.spring_thymeleaf.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class CoursDto {

    private UUID id;
    private String intitule;
    private String code;
}
