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
public class Eleve {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String nom;
    private String prenom;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "dossier_id", referencedColumnName = "id")
    private DossierAdministratif dossierAdministratif;

    public void setDossierAdministratif(DossierAdministratif dossierAdministratif) {
        this.dossierAdministratif = dossierAdministratif;
        if (dossierAdministratif != null && dossierAdministratif.getEleve() == null) {
            dossierAdministratif.setEleve(this);
        }
    }

    @ManyToOne
    @JoinColumn(name = "filiere_id", referencedColumnName = "id", nullable = false)
    private Filiere filiere;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "eleve_cours",
            joinColumns = @JoinColumn(name = "eleve_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "cours_id", referencedColumnName = "id")
    )
    private List<Cours> coursList;

}
