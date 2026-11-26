package tn.esprit.autoloc.domain.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.service.IReservationService;
import tn.esprit.autoloc.domain.web.dto.ReservationRequestDTO;
import tn.esprit.autoloc.domain.web.dto.ReservationResponseDTO;

import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Tag(name = "Reservations", description = "Gestion des réservations")
public class ReservationController {
    private final IReservationService reservationService;

    @GetMapping
    @Operation(summary = "Lister les réservations")
    public List<ReservationResponseDTO> findAll() { return reservationService.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une réservation")
    public ReservationResponseDTO findById(@PathVariable Long id) { return reservationService.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une réservation")
    public ReservationResponseDTO create(@Valid @RequestBody ReservationRequestDTO reservation) {
        return reservationService.create(reservation);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une réservation")
    public ReservationResponseDTO update(@PathVariable Long id, @Valid @RequestBody ReservationRequestDTO reservation) {
        return reservationService.update(id, reservation);
    }

    @PutMapping("/{id}/confirmer")
    @Operation(summary = "Confirmer une réservation")
    public ReservationResponseDTO confirmer(@PathVariable Long id) {
        return reservationService.confirmer(id);
    }

    @PutMapping("/{id}/annuler")
    @Operation(summary = "Annuler une réservation")
    public ReservationResponseDTO annuler(@PathVariable Long id) {
        return reservationService.annuler(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une réservation")
    public void deleteById(@PathVariable Long id) { reservationService.deleteById(id); }
}
