package tn.esprit.autoloc.domain.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.service.IAgenceService;
import tn.esprit.autoloc.domain.web.dto.AgenceDTO;

import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
@Tag(name = "Agences", description = "Gestion des agences")
public class AgenceController {
    private final IAgenceService agenceService;

    @GetMapping
    @Operation(summary = "Lister les agences")
    public List<AgenceDTO> findAll() {
        return agenceService.listerToutes();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une agence")
    public AgenceDTO findById(@PathVariable Long id) {
        return agenceService.obtenirParId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une agence")
    public AgenceDTO create(@Valid @RequestBody AgenceDTO agence) {
        return agenceService.creer(agence);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une agence")
    public AgenceDTO update(@PathVariable Long id, @Valid @RequestBody AgenceDTO agence) {
        return agenceService.modifier(id, agence);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une agence")
    public void deleteById(@PathVariable Long id) {
        agenceService.deleteById(id);
    }
}
