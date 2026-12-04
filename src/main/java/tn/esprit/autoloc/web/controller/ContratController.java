package tn.esprit.autoloc.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.ContratService;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.mapper.ContratMapper;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
public class ContratController {

    private final ContratService contratService;
    private final ContratMapper contratMapper;

    public ContratController(ContratService contratService, ContratMapper contratMapper) {
        this.contratService = contratService;
        this.contratMapper = contratMapper;
    }

    // 1. Récupérer tous les contrats (GET http://localhost:8081/api/contrats)
    @GetMapping
    public ResponseEntity<List<ContratDTO>> getAllContrats() {
        List<ContratDTO> contrats = contratService.getAllContrats()
                .stream()
                .map(contratMapper::toDTO)
                .toList();
        return ResponseEntity.ok(contrats);
    }

    // 2. Récupérer un contrat par son ID (GET http://localhost:8081/api/contrats/{id})
    @GetMapping("/{id}")
    public ResponseEntity<ContratDTO> getContratById(@PathVariable Long id) {
        return contratService.getContratById(id)
                .map(contratMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Créer un nouveau contrat (POST http://localhost:8081/api/contrats)
    @PostMapping
    public ResponseEntity<ContratDTO> createContrat(@RequestBody ContratDTO contratDTO) {
        Contrat created = contratService.createOrUpdateContrat(contratMapper.toEntity(contratDTO));
        return ResponseEntity.status(HttpStatus.CREATED).body(contratMapper.toDTO(created));
    }

    // 4. Mettre à jour un contrat existant (PUT http://localhost:8081/api/contrats/{id})
    @PutMapping("/{id}")
    public ResponseEntity<ContratDTO> updateContrat(@PathVariable Long id, @RequestBody ContratDTO contratDTO) {
        return contratService.getContratById(id)
                .map(existingContrat -> {
                    Contrat contrat = contratMapper.toEntity(contratDTO);
                    contrat.setIdContrat(id);
                    Contrat updated = contratService.createOrUpdateContrat(contrat);
                    return ResponseEntity.ok(contratMapper.toDTO(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Supprimer un contrat (DELETE http://localhost:8081/api/contrats/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContrat(@PathVariable Long id) {
        if (contratService.getContratById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        contratService.deleteContrat(id);
        return ResponseEntity.noContent().build();
    }
}