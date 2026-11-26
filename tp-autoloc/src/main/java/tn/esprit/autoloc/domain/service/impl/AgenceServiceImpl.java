package tn.esprit.autoloc.domain.service.impl;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.web.dto.AgenceDTO;
import tn.esprit.autoloc.domain.web.mapper.AgenceMapper;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.repository.IAgenceRepository;
import tn.esprit.autoloc.domain.service.IAgenceService;

@Service
@RequiredArgsConstructor

@Transactional

public class AgenceServiceImpl implements IAgenceService {
    private final IAgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;
    @Override
    public AgenceDTO creer(AgenceDTO dto) {
        if (dto.getId() != null) {
            throw new IllegalArgumentException("Une nouvelle agence ne doit pas avoir d'identifiant");
        }
        Agence agence = agenceMapper.toEntity(dto);
        Agence saved = agenceRepository.save(agence);
        return agenceMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public AgenceDTO obtenirParId(Long id) {
        Agence agence = agenceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Agence", id));
        return agenceMapper.toDto(agence);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgenceDTO> listerToutes() {
        return agenceRepository.findAll().stream()
                .map(agenceMapper::toDto)
                .toList();
    }

    @Override
    public AgenceDTO modifier(Long id, AgenceDTO dto) {
        Agence agence = agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
        agence.setNom(dto.getNom());
        agence.setVille(dto.getVille());
        agence.setAdresse(dto.getAdresse());
        agence.setTelephone(dto.getTelephone());
        return agenceMapper.toDto(agenceRepository.save(agence));
    }

    @Override
    @Transactional(readOnly = true)
    public long count() {
        return agenceRepository.count();
    }

    @Override
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", id);
        }
        agenceRepository.deleteById(id);
    }
}
