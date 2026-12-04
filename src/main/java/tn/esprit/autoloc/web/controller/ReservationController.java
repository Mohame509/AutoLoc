package tn.esprit.autoloc.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.ReservationService;
import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.web.mapper.ReservationMapper;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;
    private final ReservationMapper reservationMapper;

    public ReservationController(ReservationService reservationService, ReservationMapper reservationMapper) {
        this.reservationService = reservationService;
        this.reservationMapper = reservationMapper;
    }

    // 1. Récupérer toutes les réservations (GET http://localhost:8081/api/reservations)
    @GetMapping
    public ResponseEntity<List<ReservationDTO>> getAllReservations() {
        List<ReservationDTO> reservations = reservationService.getAllReservations()
                .stream()
                .map(reservationMapper::toDTO)
                .toList();
        return ResponseEntity.ok(reservations);
    }

    // 2. Récupérer une réservation par son ID (GET http://localhost:8081/api/reservations/{id})
    @GetMapping("/{id}")
    public ResponseEntity<ReservationDTO> getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id)
                .map(reservationMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. Créer une nouvelle réservation (POST http://localhost:8081/api/reservations)
    @PostMapping
    public ResponseEntity<ReservationDTO> createReservation(@RequestBody ReservationDTO reservationDTO) {
        Reservation createdReservation = reservationService.createOrUpdateReservation(reservationMapper.toEntity(reservationDTO));
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationMapper.toDTO(createdReservation));
    }

    // 4. Mettre à jour une réservation existante (PUT http://localhost:8081/api/reservations/{id})
    @PutMapping("/{id}")
    public ResponseEntity<ReservationDTO> updateReservation(@PathVariable Long id, @RequestBody ReservationDTO reservationDTO) {
        return reservationService.getReservationById(id)
                .map(existingReservation -> {
                    Reservation reservation = reservationMapper.toEntity(reservationDTO);
                    reservation.setIdReservation(id);
                    Reservation updatedReservation = reservationService.createOrUpdateReservation(reservation);
                    return ResponseEntity.ok(reservationMapper.toDTO(updatedReservation));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Supprimer une réservation (DELETE http://localhost:8081/api/reservations/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable Long id) {
        if (reservationService.getReservationById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        reservationService.deleteReservation(id);
        return ResponseEntity.noContent().build();
    }
}