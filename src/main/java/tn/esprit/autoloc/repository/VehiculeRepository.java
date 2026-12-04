package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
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
}
