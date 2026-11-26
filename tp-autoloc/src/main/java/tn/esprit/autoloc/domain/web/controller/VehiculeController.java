package tn.esprit.autoloc.domain.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.service.IVehiculeService;
import tn.esprit.autoloc.domain.web.dto.VehiculeDTO;

import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Vehicules", description = "Gestion des véhicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @GetMapping
    @Operation(summary = "Lister les véhicules")
    public List<VehiculeDTO> findAll() { return vehiculeService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule")
    public VehiculeDTO findById(@PathVariable Long id) { return vehiculeService.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un véhicule")
    public VehiculeDTO create(@Valid @RequestBody VehiculeDTO vehicule) { return vehiculeService.create(vehicule); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    public VehiculeDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeDTO vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @PutMapping("/{id}/agence/{agenceId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Affecter un véhicule à une agence")
    public void affecterAAgence(@PathVariable Long id, @PathVariable Long agenceId) {
        vehiculeService.affecterVehiculeAAgence(id, agenceId);
    }

    @PutMapping("/{id}/agence")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Désaffecter un véhicule de son agence")
    public void desaffecterDeAgence(@PathVariable Long id) {
        vehiculeService.desaffecterVehiculeDeAgence(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un véhicule")
    public void deleteById(@PathVariable Long id) { vehiculeService.deleteById(id); }
}
