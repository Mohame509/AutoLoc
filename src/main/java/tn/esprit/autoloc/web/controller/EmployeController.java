package tn.esprit.autoloc.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.EmployeService;
import tn.esprit.autoloc.web.dto.EmployeDTO;
import tn.esprit.autoloc.web.mapper.EmployeMapper;

import java.util.List;

@RestController
@RequestMapping("/api/employes")
public class EmployeController {

    private final EmployeService employeService;
    private final EmployeMapper employeMapper;

    public EmployeController(EmployeService employeService, EmployeMapper employeMapper) {
        this.employeService = employeService;
        this.employeMapper = employeMapper;
    }

    // 1. Récupérer tous les employés (GET http://localhost:8081/api/employes)
    @GetMapping
    public ResponseEntity<List<EmployeDTO>> getAllEmployes() {
        List<EmployeDTO> employes = employeService.getAllEmployes()
                .stream()
                .map(employeMapper::toDTO)
                .toList();
        return ResponseEntity.ok(employes);
    }

    // 2. Récupérer un employé par son ID (GET http://localhost:8081/api/employes/{id})
    @GetMapping("/{id}")
    public ResponseEntity<EmployeDTO> getEmployeById(@PathVariable Long id) {
        return employeService.getEmployeById(id)
                .map(employeMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Créer un nouvel employé (POST http://localhost:8081/api/employes)
    @PostMapping
    public ResponseEntity<EmployeDTO> createEmploye(@RequestBody EmployeDTO employeDTO) {
        Employe createdEmploye = employeService.createOrUpdateEmploye(employeMapper.toEntity(employeDTO));
        return ResponseEntity.status(HttpStatus.CREATED).body(employeMapper.toDTO(createdEmploye));
    }

    // 4. Mettre à jour un employé existant (PUT http://localhost:8081/api/employes/{id})
    @PutMapping("/{id}")
    public ResponseEntity<EmployeDTO> updateEmploye(@PathVariable Long id, @RequestBody EmployeDTO employeDTO) {
        return employeService.getEmployeById(id)
                .map(existingEmploye -> {
                    Employe employe = employeMapper.toEntity(employeDTO);
                    employe.setIdEmploye(id);
                    Employe updatedEmploye = employeService.createOrUpdateEmploye(employe);
                    return ResponseEntity.ok(employeMapper.toDTO(updatedEmploye));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Supprimer un employé (DELETE http://localhost:8081/api/employes/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmploye(@PathVariable Long id) {
        if (employeService.getEmployeById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        employeService.deleteEmploye(id);
        return ResponseEntity.noContent().build();
    }
}