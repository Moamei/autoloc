package tn.esprit.autoloc.domain.service.impl;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.domain.repository.IContratRepository;
import tn.esprit.autoloc.domain.repository.IReservationRepository;
import tn.esprit.autoloc.domain.service.IContratService;
import tn.esprit.autoloc.domain.web.dto.ContratDTO;
import tn.esprit.autoloc.domain.web.mapper.ContratMapper;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ContratServiceImpl implements IContratService {
    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;
    private final ContratMapper contratMapper;

    @Override
    public ContratDTO create(ContratDTO contrat) {
        if (contrat.getId() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau contrat ne doit pas avoir d'identifiant");
        }
        Contrat entity = contratMapper.toEntity(contrat);
        entity.setReservation(reservationRepository.findById(contrat.getReservationId())
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", contrat.getReservationId())));
        return contratMapper.toDto(contratRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public ContratDTO findById(Long id) {
        return contratMapper.toDto(contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContratDTO> findAll() {
        return contratRepository.findAll().stream().map(contratMapper::toDto).toList();
    }

    @Override
    public ContratDTO update(Long id, ContratDTO contrat) {
        Contrat entity = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
        entity.setMontantTotal(contrat.getMontantTotal());
        entity.setDateSignature(contrat.getDateSignature());
        entity.setValide(contrat.isValide());
        entity.setReservation(reservationRepository.findById(contrat.getReservationId())
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", contrat.getReservationId())));
        return contratMapper.toDto(contratRepository.save(entity));
    }

    @Override
    public void deleteById(Long id) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));

        if (contrat.getReservation() != null) {
            contrat.getReservation().setContrat(null); // détacher avant de supprimer
        }
        contratRepository.delete(contrat);
    }
}