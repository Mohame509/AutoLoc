package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDTO;

@Mapper(componentModel = "spring", uses = EntityReferenceMapper.class)
public interface ContratMapper {

    @Mapping(source = "reservation.idReservation", target = "idReservation")
    ContratDTO toDTO(Contrat contrat);

    @Mapping(target = "idContrat", ignore = true)
    @Mapping(source = "idReservation", target = "reservation")
    @Mapping(target = "paiements", ignore = true)
    Contrat toEntity(ContratDTO dto);
}