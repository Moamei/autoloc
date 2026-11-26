package tn.esprit.autoloc.domain.service.impl;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.domain.repository.IAgenceRepository;
import tn.esprit.autoloc.domain.repository.IVehiculeRepository;
import tn.esprit.autoloc.domain.service.IVehiculeService;
import tn.esprit.autoloc.domain.web.dto.VehiculeDTO;
import tn.esprit.autoloc.domain.web.mapper.VehiculeMapper;

@Service
@RequiredArgsConstructor
@Transactional
public class VehiculeServiceImpl implements IVehiculeService {
    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public VehiculeDTO create(VehiculeDTO vehicule) {
        if (vehicule.getId() != null) {
            throw new IllegalArgumentException("Un nouveau vehicule ne doit pas avoir d'identifiant");
        }
        Vehicule entity = vehiculeMapper.toEntity(vehicule);
        if (vehicule.getAgenceId() != null) {
            entity.setAgence(obtenirAgence(vehicule.getAgenceId()));
        }
        return vehiculeMapper.toDto(vehiculeRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public VehiculeDTO findById(Long id) {
        return vehiculeMapper.toDto(obtenirVehicule(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeDTO> findAll() {
        return vehiculeRepository.findAll().stream().map(vehiculeMapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public long count() {
        return vehiculeRepository.count();
    }

    @Override
    public VehiculeDTO update(Long id, VehiculeDTO vehicule) {
        Vehicule existing = obtenirVehicule(id);
        existing.setImmatriculation(vehicule.getImmatriculation());
        existing.setMarque(vehicule.getMarque());
        existing.setModele(vehicule.getModele());
        existing.setCategorie(vehicule.getCategorie());
        existing.setTarifJournalier(vehicule.getTarifJournalier());
        existing.setStatut(vehicule.getStatut());
        if (vehicule.getAgenceId() != null) {
            deplacerVersAgence(existing, obtenirAgence(vehicule.getAgenceId()));
        } else {
            deplacerVersAgence(existing, null);
        }
        return vehiculeMapper.toDto(vehiculeRepository.save(existing));
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicule", id);
        }
        vehiculeRepository.deleteById(id);
    }

    @Override
    public void affecterVehiculeAAgence(Long vehiculeId, Long agenceId) {
        Vehicule vehicule = obtenirVehicule(vehiculeId);
        deplacerVersAgence(vehicule, obtenirAgence(agenceId));
        vehiculeRepository.save(vehicule);
    }

    @Override
    public void desaffecterVehiculeDeAgence(Long vehiculeId) {
        Vehicule vehicule = obtenirVehicule(vehiculeId);
        deplacerVersAgence(vehicule, null);
        vehiculeRepository.save(vehicule);
    }

    private Vehicule obtenirVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    private Agence obtenirAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }

    private void deplacerVersAgence(Vehicule vehicule, Agence agence) {
        if (vehicule.getAgence() != null) {
            vehicule.getAgence().getVehicules().remove(vehicule);
        }
        vehicule.setAgence(agence);
        if (agence != null && !agence.getVehicules().contains(vehicule)) {
            agence.getVehicules().add(vehicule);
        }
    }
}
