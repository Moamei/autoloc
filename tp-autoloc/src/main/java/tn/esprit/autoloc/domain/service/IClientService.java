package tn.esprit.autoloc.domain.service;

import tn.esprit.autoloc.domain.web.dto.ClientDTO;

import java.util.List;

public interface IClientService {
    ClientDTO create(ClientDTO client);

    ClientDTO findById(Long id);

    List<ClientDTO> findAll();

    long count();

    ClientDTO update(Long id, ClientDTO client);

    void deleteById(Long id);
}
