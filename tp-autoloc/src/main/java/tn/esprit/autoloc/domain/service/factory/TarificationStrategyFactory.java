package tn.esprit.autoloc.domain.service.factory;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.service.strategy.ITarificationStrategy;
import tn.esprit.autoloc.domain.service.strategy.TarificationUtils;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


/**
 * Selectionne dynamiquement la TarificationStrategy adaptee a une reservation
 * (duree du sejour). Les implementations Spring sont indexees par leur code.
 */
@Component
public class TarificationStrategyFactory {
    private final Map<String, ITarificationStrategy> strategies;
    public TarificationStrategyFactory(List<ITarificationStrategy> strategyList) {
        Map<String, ITarificationStrategy> strategiesByCode = new LinkedHashMap<>();
        for (ITarificationStrategy strategy : strategyList) {
            ITarificationStrategy previous = strategiesByCode.put(strategy.getCode(), strategy);
            if (previous != null) {
                throw new IllegalStateException("Code de tarification duplique : " + strategy.getCode());
            }
        }
        this.strategies = Collections.unmodifiableMap(strategiesByCode);
    }

    public ITarificationStrategy resoudre(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("La reservation est obligatoire");
        }
        long duree = TarificationUtils.dureeEnJours(reservation);
        String code = duree >= 7 ? "LONGUE_DUREE" : estWeekend(reservation) ? "WEEKEND" : "STANDARD";
        ITarificationStrategy strategy = strategies.get(code);
        if (strategy == null) {
            throw new IllegalStateException("Aucune strategie de tarification configuree pour " + code);
        }
        return strategy;
    }

    private boolean estWeekend(Reservation reservation) {
        LocalDate debut = TarificationUtils.dateDebut(reservation);
        LocalDate fin = TarificationUtils.dateFin(reservation);
        for (LocalDate date = debut; date.isBefore(fin); date = date.plusDays(1)) {
            if (date.getDayOfWeek() == DayOfWeek.SATURDAY
                    || date.getDayOfWeek() == DayOfWeek.SUNDAY) {
                return true;
            }
        }
        return false;
    }
}
