package tn.esprit.autoloc.domain.service;

import tn.esprit.autoloc.domain.web.dto.AgenceDTO;

import java.util.List;

public interface IAgenceService {
    AgenceDTO creer(AgenceDTO agence);

    AgenceDTO obtenirParId(Long id);

    List<AgenceDTO> listerToutes();

    AgenceDTO modifier(Long id, AgenceDTO agence);

    long count();

    void deleteById(Long id);
}
