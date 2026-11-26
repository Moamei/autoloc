package tn.esprit.autoloc.domain.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.service.IContratService;
import tn.esprit.autoloc.domain.web.dto.ContratDTO;

import java.util.List;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@Tag(name = "Contrats", description = "Gestion des contrats de location")
public class ContratController {
    private final IContratService contratService;
    @GetMapping
    @Operation(summary = "Lister les contrats")
    public List<ContratDTO> findAll() { return contratService.findAll(); }
    @GetMapping("/{id}")
    @Operation(summary = "Consulter un contrat")
    public ContratDTO findById(@PathVariable Long id) { return contratService.findById(id);}
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un contrat")
    public ContratDTO create(@Valid @RequestBody ContratDTO contrat) { return
            contratService.create(contrat); }
    @PutMapping("/{id}")
    @Operation(summary = "Modifier un contrat")
    public ContratDTO update(@PathVariable Long id, @Valid @RequestBody ContratDTO contrat) {
        return contratService.update(id, contrat);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un contrat")
    public void deleteById(@PathVariable Long id) {
        contratService.deleteById(id); }

}
