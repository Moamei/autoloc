package tn.esprit.autoloc.domain.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.paiement;
import tn.esprit.autoloc.domain.service.IPaiementService;

import java.util.List;

@RestController
@RequestMapping("/paiements")
@RequiredArgsConstructor
@Tag(name = "Paiements", description = "Consultation des paiements")
public class PaiementController {
    private final IPaiementService paiementService;

    @GetMapping
    @Operation(summary = "Lister les paiements")
    public List<paiement> findAll() { return paiementService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un paiement")
    public paiement findById(@PathVariable Long id) { return paiementService.findById(id); }
}
