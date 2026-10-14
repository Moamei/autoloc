package tn.esprit.autoloc.domain.service;
import java.util.List;
import tn.esprit.autoloc.domain.paiement;

public interface IPaiementService {
    paiement create(paiement paiement);

    paiement findById(Long id);

    List<paiement> findAll();

    paiement update(Long id, paiement paiement);

    void deleteById(Long id);

}
