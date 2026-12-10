package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Reservation;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // Afficher les réservations effectuées par un client
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    // Compter le nombre de réservations effectuées par chaque client
    @Query("SELECT c.idClient, COUNT(r) FROM Client c LEFT JOIN Reservation r ON r.client = c GROUP BY c.idClient")
    List<Object[]> countReservationsByClient();
}
