package tn.esprit.autoloc.domain.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.web.dto.ClientDTO;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientDTO toDto(Client client);

    Client toEntity(ClientDTO dto);
}
