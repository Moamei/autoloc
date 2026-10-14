package tn.esprit.autoloc.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
}
