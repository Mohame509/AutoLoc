package tn.esprit.autoloc.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.MaintenanceService;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.web.mapper.MaintenanceMapper;

import java.util.List;

@RestController
@RequestMapping("/api/maintenances")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;
    private final MaintenanceMapper maintenanceMapper;

    public MaintenanceController(MaintenanceService maintenanceService, MaintenanceMapper maintenanceMapper) {
        this.maintenanceService = maintenanceService;
        this.maintenanceMapper = maintenanceMapper;
    }

    // 1. Récupérer toutes les maintenances (GET http://localhost:8081/api/maintenances)
    @GetMapping
    public ResponseEntity<List<MaintenanceDTO>> getAllMaintenances() {
        List<MaintenanceDTO> maintenances = maintenanceService.getAllMaintenances()
                .stream()
                .map(maintenanceMapper::toDTO)
                .toList();
        return ResponseEntity.ok(maintenances);
    }

    // 2. Récupérer une maintenance par son ID (GET http://localhost:8081/api/maintenances/{id})
    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceDTO> getMaintenanceById(@PathVariable Long id) {
        return maintenanceService.getMaintenanceById(id)
                .map(maintenanceMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Créer une nouvelle maintenance (POST http://localhost:8081/api/maintenances)
    @PostMapping
    public ResponseEntity<MaintenanceDTO> createMaintenance(@RequestBody MaintenanceDTO maintenanceDTO) {
        Maintenance createdMaintenance = maintenanceService.createOrUpdateMaintenance(maintenanceMapper.toEntity(maintenanceDTO));
        return ResponseEntity.status(HttpStatus.CREATED).body(maintenanceMapper.toDTO(createdMaintenance));
    }

    // 4. Mettre à jour une maintenance existante (PUT http://localhost:8081/api/maintenances/{id})
    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceDTO> updateMaintenance(@PathVariable Long id, @RequestBody MaintenanceDTO maintenanceDTO) {
        return maintenanceService.getMaintenanceById(id)
                .map(existingMaintenance -> {
                    Maintenance maintenance = maintenanceMapper.toEntity(maintenanceDTO);
                    maintenance.setIdMaintenance(id);
                    Maintenance updatedMaintenance = maintenanceService.createOrUpdateMaintenance(maintenance);
                    return ResponseEntity.ok(maintenanceMapper.toDTO(updatedMaintenance));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Supprimer une maintenance (DELETE http://localhost:8081/api/maintenances/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaintenance(@PathVariable Long id) {
        if (maintenanceService.getMaintenanceById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        maintenanceService.deleteMaintenance(id);
        return ResponseEntity.noContent().build();
    }
}