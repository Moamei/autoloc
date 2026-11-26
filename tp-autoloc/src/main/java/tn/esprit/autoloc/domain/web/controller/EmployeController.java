package tn.esprit.autoloc.domain.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.service.IEmployeService;

import java.util.List;

@RestController
@RequestMapping("/employes")
@RequiredArgsConstructor
@Tag(name = "Employes", description = "Gestion des employés")
public class EmployeController {
    private final IEmployeService employeService;

    @GetMapping
    @Operation(summary = "Lister les employés")
    public List<Employe> findAll() { return employeService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un employé")
    public Employe findById(@PathVariable Long id) { return employeService.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un employé")
    public Employe create(@RequestBody Employe employe) { return employeService.create(employe); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un employé")
    public Employe update(@PathVariable Long id, @RequestBody Employe employe) {
        return employeService.update(id, employe);
    }

    @PutMapping("/{id}/agence/{agenceId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Affecter un employé à une agence")
    public void affecterAAgence(@PathVariable Long id, @PathVariable Long agenceId) {
        employeService.affecterEmployeAAgence(id, agenceId);
    }

    @PutMapping("/{id}/agence")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Désaffecter un employé de son agence")
    public void desaffecterDeAgence(@PathVariable Long id) {
        employeService.desaffecterEmployeDeAgence(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un employé")
    public void deleteById(@PathVariable Long id) { employeService.deleteById(id); }
}
