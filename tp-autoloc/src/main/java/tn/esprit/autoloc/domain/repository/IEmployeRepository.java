package tn.esprit.autoloc.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Equipement;

public interface IEmployeRepository extends JpaRepository<Employe, Long>  {
}
