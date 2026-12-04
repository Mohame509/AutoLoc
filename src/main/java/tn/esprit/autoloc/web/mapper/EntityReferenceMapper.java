package tn.esprit.autoloc.web.mapper;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.*;

@Component
public class EntityReferenceMapper {

    private final EntityManager em;

    public EntityReferenceMapper(EntityManager em) {
        this.em = em;
    }

    public Agence toAgence(Long id) {
        return id == null ? null : em.getReference(Agence.class, id);
    }

    public Vehicule toVehicule(Long id) {
        return id == null ? null : em.getReference(Vehicule.class, id);
    }

    public Reservation toReservation(Long id) {
        return id == null ? null : em.getReference(Reservation.class, id);
    }

    public Contrat toContrat(Long id) {
        return id == null ? null : em.getReference(Contrat.class, id);
    }

    public Client toClient(Long id) {
        return id == null ? null : em.getReference(Client.class, id);
    }

    public Equipement toEquipement(Long id) {
        return id == null ? null : em.getReference(Equipement.class, id);
    }
}