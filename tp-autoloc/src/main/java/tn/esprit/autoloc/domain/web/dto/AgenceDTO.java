package tn.esprit.autoloc.domain.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;
import jakarta.validation.constraints.NotBlank;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgenceDTO {
    private Long id;
    @NotBlank
    private String nom;
    @NotBlank
    private String ville;
    @NotBlank
    private String adresse;
    @NotBlank
    private String telephone;
}
