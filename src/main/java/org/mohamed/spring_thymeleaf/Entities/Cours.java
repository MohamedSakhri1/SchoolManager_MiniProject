package org.mohamed.spring_thymeleaf.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
public class Cours {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String code;
    private String intitule;

    @ManyToOne
    @JoinColumn(name = "filiere_id", referencedColumnName = "id")
    private Filiere filiere;

    @ManyToMany(mappedBy = "coursList", fetch = FetchType.LAZY)
    private List<Eleve> eleves;

    @PreRemove
    private void removeCoursFromEleves() {
        if (eleves != null) {
            for (Eleve eleve : eleves) {
                eleve.getCoursList().remove(this);
            }
        }
    }
}
