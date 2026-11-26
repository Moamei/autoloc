package tn.esprit.autoloc.domain.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.web.dto.ReservationRequestDTO;
import tn.esprit.autoloc.domain.web.dto.ReservationResponseDTO;

import java.math.BigDecimal;
import java.time.LocalDate;

@Mapper(componentModel = "spring")
public interface ReservationMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "statutReservation", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    @Mapping(target = "dateDebut", source = "dateDebut", qualifiedByName = "toEntityDate")
    @Mapping(target = "dateFin", source = "dateFin", qualifiedByName = "toEntityDate")
    Reservation toEntity(ReservationRequestDTO request);

    @Mapping(target = "statut", source = "reservation.statutReservation")
    @Mapping(target = "dateDebut", source = "reservation.dateDebut", qualifiedByName = "toDtoDate")
    @Mapping(target = "dateFin", source = "reservation.dateFin", qualifiedByName = "toDtoDate")
    @Mapping(target = "clientId", source = "reservation.client.id")
    @Mapping(target = "clientNomComplet",
            expression = "java(reservation.getClient().getPrenom() + \" \" + reservation.getClient().getNom())")
    @Mapping(target = "vehiculeId", source = "reservation.vehicule.idVehicule")
    @Mapping(target = "vehiculeImmatriculation", source = "reservation.vehicule.immatriculation")
    @Mapping(target = "tarifEstime", source = "tarifEstime")
    ReservationResponseDTO toDto(Reservation reservation, BigDecimal tarifEstime);

    @Named("toEntityDate")
    default String toEntityDate(LocalDate date) {
        return date == null ? null : date.toString();
    }

    @Named("toDtoDate")
    default LocalDate toDtoDate(String date) {
        return date == null ? null : LocalDate.parse(date);
    }
}
