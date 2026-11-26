package tn.esprit.autoloc.domain.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.paiement;
import tn.esprit.autoloc.domain.web.dto.PaiementDTO;

@Mapper(componentModel = "spring")
public interface PaiementMapper {
    @Mapping(target = "id", source = "idPaiement")
    @Mapping(target = "contratId", source = "contrat.id")
    PaiementDTO toDto(paiement paiement);

    @Mapping(target = "idPaiement", source = "id")
    @Mapping(target = "contrat", ignore = true)
    paiement toEntity(PaiementDTO dto);
}
