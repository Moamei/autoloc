package tn.esprit.autoloc.domain.web.dto;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ReservationDatesValidator.class)
public @interface ReservationDatesValid {
    String message() default "La date de fin doit etre posterieure a la date de debut";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
