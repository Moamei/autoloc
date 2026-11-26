package tn.esprit.autoloc.domain.service;

import tn.esprit.autoloc.domain.web.dto.ReservationRequestDTO;
import tn.esprit.autoloc.domain.web.dto.ReservationResponseDTO;

import java.util.List;

public interface IReservationService {
    ReservationResponseDTO create(ReservationRequestDTO reservation);

    ReservationResponseDTO findById(Long id);

    List<ReservationResponseDTO> findAll();

    ReservationResponseDTO update(Long id, ReservationRequestDTO reservation);

    ReservationResponseDTO confirmer(Long id);

    ReservationResponseDTO annuler(Long id);

    void deleteById(Long id);
}
