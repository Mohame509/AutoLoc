package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.VehiculeService;
import tn.esprit.autoloc.web.dto.VehiculeDTO;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    private final VehiculeService vehiculeService;
    private final VehiculeMapper vehiculeMapper;

    public VehiculeController(VehiculeService vehiculeService, VehiculeMapper vehiculeMapper) {
        this.vehiculeService = vehiculeService;
        this.vehiculeMapper = vehiculeMapper;
    }

    // 1. Récupérer tous les véhicules (GET http://localhost:8081/api/vehicules)
    @GetMapping
    public ResponseEntity<List<VehiculeDTO>> getAllVehicules() {
        List<VehiculeDTO> vehicules = vehiculeService.getAllVehicules()
                .stream()
                .map(vehiculeMapper::toDTO)
                .toList();
        return ResponseEntity.ok(vehicules);
    }

    // 2. Récupérer un véhicule par son ID (GET http://localhost:8081/api/vehicules/{id})
    @GetMapping("/{id}")
    public ResponseEntity<VehiculeDTO> getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id)
                .map(vehiculeMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Créer un nouveau véhicule (POST http://localhost:8081/api/vehicules)
    @PostMapping
    public ResponseEntity<VehiculeDTO> createVehicule(@RequestBody VehiculeDTO vehiculeDTO) {
        Vehicule createdVehicule = vehiculeService.createOrUpdateVehicule(vehiculeMapper.toEntity(vehiculeDTO));
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeMapper.toDTO(createdVehicule));
    }

    // 4. Mettre à jour un véhicule existant (PUT http://localhost:8081/api/vehicules/{id})
    @PutMapping("/{id}")
    public ResponseEntity<VehiculeDTO> updateVehicule(@PathVariable Long id, @RequestBody VehiculeDTO vehiculeDTO) {
        return vehiculeService.getVehiculeById(id)
                .map(existingVehicule -> {
                    Vehicule vehicule = vehiculeMapper.toEntity(vehiculeDTO);
                    vehicule.setIdVehicule(id);
                    // Si le client n'envoie pas idEquipements, on garde les équipements existants
                    if (vehiculeDTO.getIdEquipements() == null) {
                        vehicule.setEquipements(existingVehicule.getEquipements());
                    }
                    Vehicule updatedVehicule = vehiculeService.createOrUpdateVehicule(vehicule);
                    return ResponseEntity.ok(vehiculeMapper.toDTO(updatedVehicule));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Supprimer un véhicule (DELETE http://localhost:8081/api/vehicules/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicule(@PathVariable Long id) {
        if (vehiculeService.getVehiculeById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        vehiculeService.deleteVehicule(id);
        return ResponseEntity.noContent().build();
    }

    // Scénario 1 : Véhicules d'une marque précise
    @Operation(summary = "Rechercher les véhicules par marque exacte (Scénario 1)")
    @GetMapping("/marque/{marque}")
    public ResponseEntity<List<VehiculeDTO>> getVehiculesByMarque(
            @Parameter(description = "Marque exacte du véhicule", example = "Toyota")
            @PathVariable String marque
    ) {
        return ResponseEntity.ok(toDtoList(vehiculeService.getVehiculesByMarque(marque)));
    }

    // Scénario 2 : Véhicules d'une catégorie donnée
    @Operation(summary = "Rechercher les véhicules par catégorie (Scénario 2)")
    @GetMapping("/categorie")
    public ResponseEntity<List<VehiculeDTO>> getVehiculesByCategorie(
            @Parameter(
                    description = "Catégorie du véhicule",
                    example = "SUV",
                    schema = @Schema(implementation = CategorieVehicule.class)
            )
            @RequestParam String categorie
    ) {
        CategorieVehicule categorieEnum = parseEnum(CategorieVehicule.class, categorie, "catégorie");
        return ResponseEntity.ok(toDtoList(vehiculeService.getVehiculesByCategorie(categorieEnum)));
    }

    // Scénario 3 : Véhicules ayant le statut DISPONIBLE (ou un autre statut)
    @Operation(summary = "Rechercher les véhicules par statut, DISPONIBLE par défaut (Scénario 3)")
    @GetMapping("/statut")
    public ResponseEntity<List<VehiculeDTO>> getVehiculesByStatut(
            @Parameter(
                    description = "Statut du véhicule",
                    example = "DISPONIBLE",
                    schema = @Schema(implementation = StatutVehicule.class)
            )
            @RequestParam(defaultValue = "DISPONIBLE") String statut
    ) {
        StatutVehicule statutEnum = parseEnum(StatutVehicule.class, statut, "statut");
        return ResponseEntity.ok(toDtoList(vehiculeService.getVehiculesByStatut(statutEnum)));
    }

    private List<VehiculeDTO> toDtoList(List<Vehicule> vehicules) {
        return vehicules.stream()
                .map(vehiculeMapper::toDTO)
                .toList();
    }

    private <E extends Enum<E>> E parseEnum(Class<E> enumType, String rawValue, String fieldLabel) {
        try {
            return Enum.valueOf(enumType, rawValue.trim().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Valeur invalide pour " + fieldLabel + " : '" + rawValue
                            + "'. Valeurs autorisées : " + Arrays.toString(enumType.getEnumConstants())
            );
        }
    }
}