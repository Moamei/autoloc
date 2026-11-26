package tn.esprit.autoloc.domain.service.strategy;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;

@Component
public class TarifWeekendStrategy implements ITarificationStrategy {
    private static final BigDecimal REMISE_WEEKEND = new BigDecimal("0.90");

    @Override
    public BigDecimal calculerTarif(Vehicule vehicule, Reservation reservation) {
        if (vehicule == null) {
            throw new IllegalArgumentException("Le vehicule est obligatoire");
        }
        TarificationUtils.validerTarification(reservation, vehicule.getTarifJournalier());
        return vehicule.getTarifJournalier()
                .multiply(BigDecimal.valueOf(TarificationUtils.dureeEnJours(reservation)))
                .multiply(REMISE_WEEKEND);
    }

    @Override
    public String getCode() {
        return "WEEKEND";
    }
}
