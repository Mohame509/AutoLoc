package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeDTO;

@Mapper(componentModel = "spring", uses = EntityReferenceMapper.class)
public interface EmployeMapper {

    @Mapping(source = "agence.idAgence", target = "idAgence")
    EmployeDTO toDTO(Employe employe);

    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(source = "idAgence", target = "agence")
    Employe toEntity(EmployeDTO dto);
}