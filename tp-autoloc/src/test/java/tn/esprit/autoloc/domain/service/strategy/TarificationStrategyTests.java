package tn.esprit.autoloc.domain.service.strategy;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.service.factory.TarificationStrategyFactory;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TarificationStrategyTests {
    private final TarifStandardStrategy standard = new TarifStandardStrategy();
    private final TarifWeekendStrategy weekend = new TarifWeekendStrategy();
    private final TarifLongueDureeStrategy longueDuree = new TarifLongueDureeStrategy();
    private final TarificationStrategyFactory factory =
            new TarificationStrategyFactory(List.of(standard, weekend, longueDuree));

    @Test
    void choisitLeTarifStandardEtCalculeLeMontantJournalier() {
        Reservation reservation = reservation("2026-11-24", "2026-11-27");

        assertEquals("STANDARD", factory.resoudre(reservation).getCode());
        assertEquals(0, standard.calculerTarif(vehicule(), reservation)
                .compareTo(new BigDecimal("300")));
    }

    @Test
    void choisitLeTarifWeekendPourUnePeriodeIncluantLeWeekend() {
        Reservation reservation = reservation("2026-11-27", "2026-11-30");

        assertEquals("WEEKEND", factory.resoudre(reservation).getCode());
        assertEquals(0, weekend.calculerTarif(vehicule(), reservation)
                .compareTo(new BigDecimal("270.00")));
    }

    @Test
    void leTarifLongueDureeEstPrioritaireEtAppliqueLaRemise() {
        Reservation reservation = reservation("2026-11-23", "2026-11-30");

        assertEquals("LONGUE_DUREE", factory.resoudre(reservation).getCode());
        assertEquals(0, longueDuree.calculerTarif(vehicule(), reservation)
                .compareTo(new BigDecimal("560.00")));
    }

    @Test
    void refuseUnePeriodeInvalide() {
        Reservation reservation = reservation("2026-11-24", "2026-11-24");

        assertThrows(IllegalArgumentException.class, () -> factory.resoudre(reservation));
    }

    private Vehicule vehicule() {
        Vehicule vehicule = new Vehicule();
        vehicule.setTarifJournalier(new BigDecimal("100"));
        return vehicule;
    }

    private Reservation reservation(String debut, String fin) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(debut);
        reservation.setDateFin(fin);
        return reservation;
    }
}
