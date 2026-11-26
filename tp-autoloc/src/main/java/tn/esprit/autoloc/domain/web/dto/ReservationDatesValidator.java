package tn.esprit.autoloc.domain.web.dto;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ReservationDatesValidator
        implements ConstraintValidator<ReservationDatesValid, ReservationRequestDTO> {
    @Override
    public boolean isValid(ReservationRequestDTO request, ConstraintValidatorContext context) {
        return request == null
                || request.getDateDebut() == null
                || request.getDateFin() == null
                || request.getDateFin().isAfter(request.getDateDebut());
    }
}
