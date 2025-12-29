package org.mohamed.spring_thymeleaf.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
public class DossierAdministratif {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String numeroInscription;
    private LocalDateTime dateCreation;


    @OneToOne(mappedBy = "dossierAdministratif")
    private Eleve eleve;

    public DossierAdministratif() {

    }


    public void setEleve(Eleve eleve) {
        this.eleve = eleve;
        if(eleve.getDossierAdministratif() == null) {
            eleve.setDossierAdministratif(this);
        }
    }
}
