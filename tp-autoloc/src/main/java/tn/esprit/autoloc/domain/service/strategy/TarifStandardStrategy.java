package tn.esprit.autoloc.domain.service.strategy;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;

@Component
public class TarifStandardStrategy implements ITarificationStrategy {
    @Override
    public BigDecimal calculerTarif(Vehicule vehicule, Reservation reservation) {
        if (vehicule == null) {
            throw new IllegalArgumentException("Le vehicule est obligatoire");
        }
        TarificationUtils.validerTarification(reservation, vehicule.getTarifJournalier());
        return vehicule.getTarifJournalier()
                .multiply(BigDecimal.valueOf(TarificationUtils.dureeEnJours(reservation)));
    }
    @Override
    public String getCode() {
        return "STANDARD";
    }
}
