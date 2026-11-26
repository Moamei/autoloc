package tn.esprit.autoloc.domain.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;
import tn.esprit.autoloc.domain.enums.CategorieVehicule;
import tn.esprit.autoloc.domain.enums.StatutVehicule;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehiculeDTO {
    private Long id;
    @NotBlank
    private String immatriculation;
    @NotBlank
    private String marque;
    @NotBlank
    private String modele;
    @NotNull
    private CategorieVehicule categorie;
    @NotNull
    @PositiveOrZero
    private BigDecimal tarifJournalier;
    @NotNull
    private StatutVehicule statut;
    private Long agenceId;
}
