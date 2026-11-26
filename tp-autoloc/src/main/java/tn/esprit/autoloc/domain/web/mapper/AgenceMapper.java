package tn.esprit.autoloc.domain.web.mapper;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.web.dto.AgenceDTO;

@Mapper(componentModel = "spring")
public interface AgenceMapper {
    @org.mapstruct.Mapping(target = "id", source = "idAgence")
    AgenceDTO toDto(Agence agence);

    @org.mapstruct.Mapping(target = "idAgence", source = "id")
    Agence toEntity(AgenceDTO dto);
}
