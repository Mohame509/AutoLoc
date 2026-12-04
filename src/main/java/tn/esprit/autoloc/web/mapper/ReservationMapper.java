package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationDTO;

@Mapper(componentModel = "spring", uses = EntityReferenceMapper.class)
public interface ReservationMapper {

    @Mapping(source = "client.idClient", target = "idClient")
    @Mapping(source = "vehicule.idVehicule", target = "idVehicule")
    ReservationDTO toDTO(Reservation reservation);

    @Mapping(target = "idReservation", ignore = true)
    @Mapping(source = "idClient", target = "client")
    @Mapping(source = "idVehicule", target = "vehicule")
    @Mapping(target = "contrat", ignore = true)
    Reservation toEntity(ReservationDTO dto);
}