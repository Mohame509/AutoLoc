package tn.esprit.autoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import tn.esprit.autoloc.domain.CategorieVehicule; // adaptez le package si besoin
import tn.esprit.autoloc.domain.StatutVehicule;    // adaptez le package si besoin

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class VehiculeDTO {

    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private StatutVehicule statut;
    private Long idAgence;
    private List<Long> idEquipements;

    public Long getIdVehicule() { return idVehicule; }
    public void setIdVehicule(Long idVehicule) { this.idVehicule = idVehicule; }

    public String getImmatriculation() { return immatriculation; }
    public void setImmatriculation(String immatriculation) { this.immatriculation = immatriculation; }

    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }

    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }

    public CategorieVehicule getCategorie() { return categorie; }
    public void setCategorie(CategorieVehicule categorie) { this.categorie = categorie; }

    public BigDecimal getTarifJournalier() { return tarifJournalier; }
    public void setTarifJournalier(BigDecimal tarifJournalier) { this.tarifJournalier = tarifJournalier; }

    public StatutVehicule getStatut() { return statut; }
    public void setStatut(StatutVehicule statut) { this.statut = statut; }

    public Long getIdAgence() { return idAgence; }
    public void setIdAgence(Long idAgence) { this.idAgence = idAgence; }

    public List<Long> getIdEquipements() { return idEquipements; }
    public void setIdEquipements(List<Long> idEquipements) { this.idEquipements = idEquipements; }
}