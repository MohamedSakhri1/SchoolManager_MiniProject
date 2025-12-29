package org.mohamed.spring_thymeleaf.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Filiere {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String code;
    private String nom;

    @OneToMany(mappedBy = "filiere", fetch = FetchType.LAZY)
    private List<Eleve> eleves;

    @OneToMany(mappedBy = "filiere", fetch = FetchType.LAZY)
    private List<Cours> coursList;
}
