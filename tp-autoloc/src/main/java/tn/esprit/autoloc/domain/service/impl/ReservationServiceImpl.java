package tn.esprit.autoloc.domain.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.enums.StatutReservation;
import tn.esprit.autoloc.domain.repository.IClientRepository;
import tn.esprit.autoloc.domain.repository.IReservationRepository;
import tn.esprit.autoloc.domain.repository.IVehiculeRepository;
import tn.esprit.autoloc.domain.service.IReservationService;
import tn.esprit.autoloc.domain.service.factory.TarificationStrategyFactory;
import tn.esprit.autoloc.domain.service.observer.ReservationSubject;
import tn.esprit.autoloc.domain.web.dto.ReservationRequestDTO;
import tn.esprit.autoloc.domain.web.dto.ReservationResponseDTO;
import tn.esprit.autoloc.domain.web.mapper.ReservationMapper;
import tn.esprit.autoloc.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ReservationServiceImpl implements IReservationService {
    private final IReservationRepository reservationRepository;
    private final IClientRepository clientRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final ReservationMapper reservationMapper;
    private final TarificationStrategyFactory tarificationStrategyFactory;
    private final ReservationSubject reservationSubject;

    @Override
    public ReservationResponseDTO create(ReservationRequestDTO request) {
        validerRequest(request);
        Reservation reservation = reservationMapper.toEntity(request);
        reservation.setClient(obtenirClient(request.getClientId()));
        reservation.setVehicule(obtenirVehicule(request.getVehiculeId()));
        reservation.setStatutReservation(StatutReservation.CONFIRMEE);
        Reservation saved = reservationRepository.save(reservation);
        ReservationResponseDTO response = toResponse(saved);
        reservationSubject.notifierConfirmation(saved);
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public ReservationResponseDTO findById(Long id) {
        return toResponse(obtenirReservation(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findAll() {
        return reservationRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public ReservationResponseDTO update(Long id, ReservationRequestDTO request) {
        validerRequest(request);
        Reservation reservation = obtenirReservation(id);
        reservation.setDateDebut(request.getDateDebut().toString());
        reservation.setDateFin(request.getDateFin().toString());
        reservation.setClient(obtenirClient(request.getClientId()));
        reservation.setVehicule(obtenirVehicule(request.getVehiculeId()));
        Reservation saved = reservationRepository.save(reservation);
        return toResponse(saved);
    }

    @Override
    public ReservationResponseDTO confirmer(Long id) {
        Reservation reservation = obtenirReservation(id);
        if (reservation.getStatutReservation() == StatutReservation.ANNULEE) {
            throw new IllegalArgumentException("Une reservation annulee ne peut pas etre confirmee");
        }
        if (reservation.getStatutReservation() != StatutReservation.CONFIRMEE) {
            reservation.setStatutReservation(StatutReservation.CONFIRMEE);
            reservation = reservationRepository.save(reservation);
            ReservationResponseDTO response = toResponse(reservation);
            reservationSubject.notifierConfirmation(reservation);
            return response;
        }
        return toResponse(reservation);
    }

    @Override
    public ReservationResponseDTO annuler(Long id) {
        Reservation reservation = obtenirReservation(id);
        if (reservation.getStatutReservation() != StatutReservation.ANNULEE) {
            reservation.setStatutReservation(StatutReservation.ANNULEE);
            reservation = reservationRepository.save(reservation);
            ReservationResponseDTO response = toResponse(reservation);
            reservationSubject.notifierAnnulation(reservation);
            return response;
        }
        return toResponse(reservation);
    }

    @Override
    public void deleteById(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reservation", id);
        }
        reservationRepository.deleteById(id);
    }

    private Reservation obtenirReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    private Client obtenirClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }

    private Vehicule obtenirVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    private void validerRequest(ReservationRequestDTO request) {
        if (request == null
                || request.getClientId() == null
                || request.getVehiculeId() == null
                || request.getDateDebut() == null
                || request.getDateFin() == null) {
            throw new IllegalArgumentException("Les identifiants client/vehicule et les dates sont obligatoires");
        }
        if (!request.getDateFin().isAfter(request.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin doit etre posterieure a la date de debut");
        }
    }

    private ReservationResponseDTO toResponse(Reservation reservation) {
        return reservationMapper.toDto(reservation,
                tarificationStrategyFactory.resoudre(reservation)
                        .calculerTarif(reservation.getVehicule(), reservation));
    }
}
