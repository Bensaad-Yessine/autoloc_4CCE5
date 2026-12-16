package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
	Vehicule ajouterVehicule(Vehicule vehicule);
	List<Vehicule> listerVehicules();
	Vehicule modifierVehicule(Vehicule vehicule);
	void supprimerVehicule(Long idVehicule);
	Vehicule getVehiculeById(Long idVehicule);

    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

	List<Vehicule> rechercherParMarque(String marque);
	List<Vehicule> rechercherParCategorie(CategorieVehicule categorie);
	List<Vehicule> rechercherParStatut(StatutVehicule statut);
	List<Vehicule> rechercherMarqueContenant(String marque);
	List<Vehicule> rechercherModeleCommencantPar(String prefixe);
	List<Vehicule> rechercherTarifSuperieurA(BigDecimal tarif);
	List<Vehicule> rechercherTarifInferieurA(BigDecimal tarif);
	List<Vehicule> rechercherTarifSuperieurOuEgalA(BigDecimal tarif);
	List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut);
	List<Vehicule> rechercherParCategories(List<CategorieVehicule> categories);
	List<Vehicule> rechercherParMarqueEtTarifInferieurA(String marque, BigDecimal tarif);
	List<Vehicule> rechercherDisponiblesParTarifCroissant();
	List<Vehicule> listerParTarifDecroissant();
	List<VehiculeDTO> getVehiculesByAgence(Long idAgence);
     void actualiserEtatVehicules();
    public void genererRapportVehicules() ;
}
