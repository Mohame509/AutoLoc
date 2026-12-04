package tn.esprit.autoloc.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.service.PaiementService;
import tn.esprit.autoloc.web.dto.PaiementDTO;
import tn.esprit.autoloc.web.mapper.PaiementMapper;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
public class PaiementController {

    private final PaiementService paiementService;
    private final PaiementMapper paiementMapper;

    public PaiementController(PaiementService paiementService, PaiementMapper paiementMapper) {
        this.paiementService = paiementService;
        this.paiementMapper = paiementMapper;
    }

    // 1. Récupérer tous les paiements (GET http://localhost:8081/api/paiements)
    @GetMapping
    public ResponseEntity<List<PaiementDTO>> getAllPaiements() {
        List<PaiementDTO> paiements = paiementService.getAllPaiements()
                .stream()
                .map(paiementMapper::toDTO)
                .toList();
        return ResponseEntity.ok(paiements);
    }

    // 2. Récupérer un paiement par son ID (GET http://localhost:8081/api/paiements/{id})
    @GetMapping("/{id}")
    public ResponseEntity<PaiementDTO> getPaiementById(@PathVariable Long id) {
        return paiementService.getPaiementById(id)
                .map(paiementMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Créer un nouveau paiement (POST http://localhost:8081/api/paiements)
    @PostMapping
    public ResponseEntity<PaiementDTO> createPaiement(@RequestBody PaiementDTO paiementDTO) {
        Paiement createdPaiement = paiementService.createOrUpdatePaiement(paiementMapper.toEntity(paiementDTO));
        return ResponseEntity.status(HttpStatus.CREATED).body(paiementMapper.toDTO(createdPaiement));
    }

    // 4. Mettre à jour un paiement existant (PUT http://localhost:8081/api/paiements/{id})
    @PutMapping("/{id}")
    public ResponseEntity<PaiementDTO> updatePaiement(@PathVariable Long id, @RequestBody PaiementDTO paiementDTO) {
        return paiementService.getPaiementById(id)
                .map(existingPaiement -> {
                    Paiement paiement = paiementMapper.toEntity(paiementDTO);
                    paiement.setIdPaiement(id);
                    Paiement updatedPaiement = paiementService.createOrUpdatePaiement(paiement);
                    return ResponseEntity.ok(paiementMapper.toDTO(updatedPaiement));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Supprimer un paiement (DELETE http://localhost:8081/api/paiements/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePaiement(@PathVariable Long id) {
        if (paiementService.getPaiementById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        paiementService.deletePaiement(id);
        return ResponseEntity.noContent().build();
    }
}