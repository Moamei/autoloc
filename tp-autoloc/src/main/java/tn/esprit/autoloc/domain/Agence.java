package tn.esprit.autoloc.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
public class Agence {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAgence;
    private String nom;
    private String ville;
    private String adresse;
    private String telephone;


    @OneToMany(mappedBy = "agence", cascade = CascadeType.ALL)
    @JsonManagedReference("agence-employes")
    private List<Employe> employes = new ArrayList<>();


    @OneToMany(mappedBy = "agence", cascade = CascadeType.ALL)
    @JsonManagedReference("agence-vehicules")
    private List<Vehicule> vehicules = new ArrayList<>();


}