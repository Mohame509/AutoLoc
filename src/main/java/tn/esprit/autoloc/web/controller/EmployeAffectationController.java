package tn.esprit.autoloc.web.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.service.EmployeService;
import tn.esprit.autoloc.web.dto.EmployeDTO;
import tn.esprit.autoloc.web.mapper.EmployeMapper;

@RestController
@RequestMapping("/api/employes")
public class EmployeAffectationController {

    private final EmployeService employeService;
    private final EmployeMapper employeMapper;

    public EmployeAffectationController(EmployeService employeService, EmployeMapper employeMapper) {
        this.employeService = employeService;
        this.employeMapper = employeMapper;
    }

    // POST http://localhost:8081/api/employes/{idEmploye}/affecter/{idAgence}
    @PostMapping("/{idEmploye}/affecter/{idAgence}")
    public ResponseEntity<EmployeDTO> affecterEmploye(
            @PathVariable Long idEmploye,
            @PathVariable Long idAgence
    ) {
        return ResponseEntity.ok(employeMapper.toDTO(employeService.affecterEmploye(idEmploye, idAgence)));
    }

    // POST http://localhost:8081/api/employes/{idEmploye}/desaffecter
    @PostMapping("/{idEmploye}/desaffecter")
    public ResponseEntity<EmployeDTO> desaffecterEmploye(@PathVariable Long idEmploye) {
        return ResponseEntity.ok(employeMapper.toDTO(employeService.desaffecterEmploye(idEmploye)));
    }
}