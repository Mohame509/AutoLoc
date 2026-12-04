package tn.esprit.autoloc.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.service.EquipementService;
import tn.esprit.autoloc.web.dto.EquipementDTO;
import tn.esprit.autoloc.web.mapper.EquipementMapper;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
public class EquipementController {

    private final EquipementService equipementService;
    private final EquipementMapper equipementMapper;

    public EquipementController(EquipementService equipementService, EquipementMapper equipementMapper) {
        this.equipementService = equipementService;
        this.equipementMapper = equipementMapper;
    }

    // 1. Récupérer tous les équipements (GET http://localhost:8081/api/equipements)
    @GetMapping
    public ResponseEntity<List<EquipementDTO>> getAllEquipements() {
        List<EquipementDTO> equipements = equipementService.getAllEquipements()
                .stream()
                .map(equipementMapper::toDTO)
                .toList();
        return ResponseEntity.ok(equipements);
    }

    // 2. Récupérer un équipement par son ID (GET http://localhost:8081/api/equipements/{id})
    @GetMapping("/{id}")
    public ResponseEntity<EquipementDTO> getEquipementById(@PathVariable Long id) {
        return equipementService.getEquipementById(id)
                .map(equipementMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Créer un nouvel équipement (POST http://localhost:8081/api/equipements)
    @PostMapping
    public ResponseEntity<EquipementDTO> createEquipement(@RequestBody EquipementDTO equipementDTO) {
        Equipement createdEquipement = equipementService.createOrUpdateEquipement(equipementMapper.toEntity(equipementDTO));
        return ResponseEntity.status(HttpStatus.CREATED).body(equipementMapper.toDTO(createdEquipement));
    }

    // 4. Mettre à jour un équipement existant (PUT http://localhost:8081/api/equipements/{id})
    @PutMapping("/{id}")
    public ResponseEntity<EquipementDTO> updateEquipement(@PathVariable Long id, @RequestBody EquipementDTO equipementDTO) {
        return equipementService.getEquipementById(id)
                .map(existingEquipement -> {
                    Equipement equipement = equipementMapper.toEntity(equipementDTO);
                    equipement.setIdEquipement(id);
                    Equipement updatedEquipement = equipementService.createOrUpdateEquipement(equipement);
                    return ResponseEntity.ok(equipementMapper.toDTO(updatedEquipement));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Supprimer un équipement (DELETE http://localhost:8081/api/equipements/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEquipement(@PathVariable Long id) {
        if (equipementService.getEquipementById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        equipementService.deleteEquipement(id);
        return ResponseEntity.noContent().build();
    }
}