package tn.esprit.autoloc.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.paiement;

public interface IPaiementRepository extends JpaRepository<paiement, Long> {
}
