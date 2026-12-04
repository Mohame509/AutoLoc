package tn.esprit.autoloc.web.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.VehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeAffectationController {

    private final VehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    public VehiculeAffectationController(VehiculeService vehiculeService, VehiculeMapper vehiculeMapper) {
        this.vehiculeService = vehiculeService;
        this.vehiculeMapper = vehiculeMapper;
    }

    // POST http://localhost:8081/api/vehicules/{idVehicule}/affecter/{idAgence}
    @PostMapping("/{idVehicule}/affecter/{idAgence}")
    public ResponseEntity<VehiculeDTO> affecterVehicule(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence
    ) {
        return ResponseEntity.ok(vehiculeMapper.toDTO(vehiculeService.affecterVehicule(idVehicule, idAgence)));
    }

    // POST http://localhost:8081/api/vehicules/{idVehicule}/equipements/{idEquipement}
    @PostMapping("/{idVehicule}/equipements/{idEquipement}")
    public ResponseEntity<VehiculeDTO> affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement
    ) {
        return ResponseEntity.ok(vehiculeMapper.toDTO(vehiculeService.affecterEquipement(idVehicule, idEquipement)));
    }

    // DELETE http://localhost:8081/api/vehicules/{idVehicule}/equipements/{idEquipement}
    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public ResponseEntity<VehiculeDTO> desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement
    ) {
        return ResponseEntity.ok(vehiculeMapper.toDTO(vehiculeService.desaffecterEquipement(idVehicule, idEquipement)));
    }
}