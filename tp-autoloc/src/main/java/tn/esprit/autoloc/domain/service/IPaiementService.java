package tn.esprit.autoloc.domain.service;

import tn.esprit.autoloc.domain.web.dto.PaiementDTO;

import java.util.List;

public interface IPaiementService {
    PaiementDTO findById(Long id);

    List<PaiementDTO> findAll();
}
