package tn.esprit.autoloc.domain.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;
import tn.esprit.autoloc.domain.enums.ModePaiement;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaiementDTO {
    private Long id;
    @NotNull
    @Positive
    private BigDecimal montant;
    @NotNull
    private LocalDate datePaiement;
    @NotNull
    private ModePaiement modePaiement;
    @NotNull
    @Positive
    private Long contratId;
}
