package tn.esprit.autoloc.domain.service.strategy;

import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public final class TarificationUtils {
    private TarificationUtils() {
    }

    public static LocalDate dateDebut(Reservation reservation) {
        return parseDate(reservation.getDateDebut(), "date de debut");
    }

    public static LocalDate dateFin(Reservation reservation) {
        return parseDate(reservation.getDateFin(), "date de fin");
    }

    public static long dureeEnJours(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("La reservation est obligatoire");
        }
        long duree = ChronoUnit.DAYS.between(dateDebut(reservation), dateFin(reservation));
        if (duree <= 0) {
            throw new IllegalArgumentException("La date de fin doit etre posterieure a la date de debut");
        }
        return duree;
    }

    public static void validerTarification(Reservation reservation, java.math.BigDecimal tarifJournalier) {
        if (reservation == null) {
            throw new IllegalArgumentException("La reservation est obligatoire");
        }
        if (tarifJournalier == null) {
            throw new IllegalArgumentException("Le tarif journalier est obligatoire");
        }
        if (tarifJournalier.signum() < 0) {
            throw new IllegalArgumentException("Le tarif journalier ne peut pas etre negatif");
        }
        dureeEnJours(reservation);
    }

    private static LocalDate parseDate(String value, String nomChamp) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("La " + nomChamp + " est obligatoire");
        }
        try {
            return LocalDate.parse(value);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException("Format invalide pour la " + nomChamp + " (attendu : yyyy-MM-dd)", exception);
        }
    }
}
