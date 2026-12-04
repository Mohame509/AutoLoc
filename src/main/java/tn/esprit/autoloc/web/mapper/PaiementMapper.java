package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.web.dto.PaiementDTO;

@Mapper(componentModel = "spring", uses = EntityReferenceMapper.class)
public interface PaiementMapper {

    @Mapping(source = "contrat.idContrat", target = "idContrat")
    PaiementDTO toDTO(Paiement paiement);

    @Mapping(target = "idPaiement", ignore = true)
    @Mapping(source = "idContrat", target = "contrat")
    Paiement toEntity(PaiementDTO dto);
}