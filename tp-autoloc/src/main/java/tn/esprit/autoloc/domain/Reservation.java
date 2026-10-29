package tn.esprit.autoloc.domain;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import tn.esprit.autoloc.domain.enums.StatutReservation;



@Entity
@Table(name = "reservation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String dateDebut;
    String dateFin;
    @Enumerated(EnumType.STRING)
    private StatutReservation statutReservation;

    @ManyToOne
    private Client client;

    @ManyToOne
    @JsonBackReference("vehicule-reservations")
    private Vehicule vehicule;

    // Côté inverse : la FK est dans Contrat
    @OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL)
    @JsonManagedReference("reservation-contrat")
    private Contrat contrat;
}
