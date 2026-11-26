package tn.esprit.autoloc.domain.service.observer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Reservation;

@Slf4j
@Component
public class StatistiquesReservationObserver implements IReservationObserver {
    @Override
    public void onReservationConfirmee(Reservation reservation) {
        log.info("[STATISTIQUES] Reservation confirmee : #{}", reservation.getId());
    }

    @Override
    public void onReservationAnnulee(Reservation reservation) {
        log.info("[STATISTIQUES] Reservation annulee : #{}", reservation.getId());
    }
}
