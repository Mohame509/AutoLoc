package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Scénario 1 : Equals (findByMarque)
    List<Vehicule> findByMarque(String marque);

    // Scénario 2 : Equals sur Enum (findByCategorie)
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Scénario 3 : Equals sur Enum (findByStatut)
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Afficher les véhicules appartenant à une agence donnée
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    // Compter le nombre de véhicules de chaque agence
    @Query("SELECT a.idAgence, COUNT(v) FROM Agence a LEFT JOIN Vehicule v ON v.agence = a GROUP BY a.idAgence")
    List<Object[]> countVehiculesByAgence();
}
