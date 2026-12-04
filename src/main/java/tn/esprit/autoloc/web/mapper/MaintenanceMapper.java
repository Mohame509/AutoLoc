package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;

@Mapper(componentModel = "spring", uses = EntityReferenceMapper.class)
public interface MaintenanceMapper {

    @Mapping(source = "vehicule.idVehicule", target = "idVehicule")
    MaintenanceDTO toDTO(Maintenance maintenance);

    @Mapping(target = "idMaintenance", ignore = true)
    @Mapping(source = "idVehicule", target = "vehicule")
    Maintenance toEntity(MaintenanceDTO dto);
}