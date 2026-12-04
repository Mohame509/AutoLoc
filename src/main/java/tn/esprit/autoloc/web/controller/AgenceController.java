package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.AgenceService;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.web.mapper.AgenceMapper;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
public class AgenceController {

    private final AgenceService agenceService;
    private final AgenceMapper agenceMapper;

    public AgenceController(AgenceService agenceService, AgenceMapper agenceMapper) {
        this.agenceService = agenceService;
        this.agenceMapper = agenceMapper;
    }

    // 1. GET http://localhost:8081/api/agences
    @GetMapping
    public ResponseEntity<List<AgenceDTO>> getAllAgences() {
        List<AgenceDTO> agences = agenceService.getAllAgences()
                .stream()
                .map(agenceMapper::toDto)
                .toList();
        return ResponseEntity.ok(agences);
    }


    @GetMapping("/{id}")
    public ResponseEntity<AgenceDTO> getAgenceById(@PathVariable Long id) {
        return agenceService.getAgenceById(id)
                .map(agenceMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PostMapping
    public ResponseEntity<AgenceDTO> createAgence(@RequestBody AgenceDTO agenceDto) {
        Agence created = agenceService.createOrUpdateAgence(agenceMapper.toEntity(agenceDto));
        return ResponseEntity.status(HttpStatus.CREATED).body(agenceMapper.toDto(created));
    }


    @PutMapping("/{id}")
    public ResponseEntity<AgenceDTO> updateAgence(@PathVariable Long id, @RequestBody AgenceDTO agenceDto) {
        return agenceService.getAgenceById(id)
                .map(existing -> {
                    Agence agence = agenceMapper.toEntity(agenceDto);
                    agence.setIdAgence(id);
                    Agence updated = agenceService.createOrUpdateAgence(agence);
                    return ResponseEntity.ok(agenceMapper.toDto(updated));
                })
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgence(@PathVariable Long id) {
        if (agenceService.getAgenceById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        agenceService.deleteAgence(id);
        return ResponseEntity.noContent().build();
    }

    // Scénario 4 : Agences situées dans une ville donnée
    @Operation(summary = "Rechercher les agences situées dans une ville donnée (Scénario 4)")
    @GetMapping("/ville/{ville}")
    public ResponseEntity<List<AgenceDTO>> getAgencesByVille(
            @Parameter(description = "Nom de la ville", example = "Tunis")
            @PathVariable String ville
    ) {
        return ResponseEntity.ok(toDtoList(agenceService.getAgencesByVille(ville)));
    }

    private List<AgenceDTO> toDtoList(List<Agence> agences) {
        return agences.stream()
                .map(agenceMapper::toDto)
                .toList();
    }
}