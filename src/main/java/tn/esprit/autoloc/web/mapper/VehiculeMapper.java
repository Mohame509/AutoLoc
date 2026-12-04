package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeDTO;

@Mapper(componentModel = "spring", uses = EntityReferenceMapper.class)
public interface VehiculeMapper {

    @Mapping(source = "agence.idAgence", target = "idAgence")
    @Mapping(source = "equipements", target = "idEquipements")
    VehiculeDTO toDTO(Vehicule vehicule);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(source = "idAgence", target = "agence")
    @Mapping(source = "idEquipements", target = "equipements")
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Vehicule toEntity(VehiculeDTO dto);

    // Utilisée par MapStruct pour convertir List<Equipement> en List<Long>
    default Long equipementToId(Equipement equipement) {
        return equipement == null ? null : equipement.getIdEquipement();
    }
}