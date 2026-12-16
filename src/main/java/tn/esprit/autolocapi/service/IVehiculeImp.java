package tn.esprit.autolocapi.service;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.Employe;
import tn.esprit.autolocapi.domain.Equipement;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.EquipementRepository;
import tn.esprit.autolocapi.repository.VehiculeRepository;
import tn.esprit.autolocapi.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Service
@AllArgsConstructor
public class IVehiculeImp implements IVehiculeService{
	private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    @Override
	public Vehicule ajouterVehicule(Vehicule vehicule) {
		return vehiculeRepository.save(vehicule);
	}

	@Override
	public List<Vehicule> listerVehicules() {
		return vehiculeRepository.findAll();
	}

	@Override
	public Vehicule modifierVehicule(Vehicule vehicule) {
		return vehiculeRepository.save(vehicule);
	}

	@Override
	public void supprimerVehicule(Long idVehicule) {
		vehiculeRepository.deleteById(idVehicule);
	}

	@Override
	public Vehicule getVehiculeById(Long idVehicule) {
		return vehiculeRepository.findById(idVehicule).orElse(null);
	}

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = vehiculeRepository.findById(idVehicule).get();
        Equipement e = equipementRepository.findById(idEquipement).get();
        v.getEquipements().add(e);
        return vehiculeRepository.save(v);
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule v = vehiculeRepository.findById(idVehicule).get();
        Equipement e = equipementRepository.findById(idEquipement).get();
        v.getEquipements().remove(e);
        return vehiculeRepository.save(v);
    }

	@Override
	public List<Vehicule> rechercherParMarque(String marque) {
		return vehiculeRepository.findByMarque(marque);
	}

	@Override
	public List<Vehicule> rechercherParCategorie(CategorieVehicule categorie) {
		return vehiculeRepository.findByCategorie(categorie);
	}

	@Override
	public List<Vehicule> rechercherParStatut(StatutVehicule statut) {
		return vehiculeRepository.findByStatut(statut);
	}

	@Override
	public List<Vehicule> rechercherMarqueContenant(String marque) {
		return vehiculeRepository.findByMarqueContainingIgnoreCase(marque);
	}

	@Override
	public List<Vehicule> rechercherModeleCommencantPar(String prefixe) {
		return vehiculeRepository.findByModeleStartingWith(prefixe);
	}

	@Override
	public List<Vehicule> rechercherTarifSuperieurA(BigDecimal tarif) {
		return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
	}

	@Override
	public List<Vehicule> rechercherTarifInferieurA(BigDecimal tarif) {
		return vehiculeRepository.findByTarifJournalierLessThan(tarif);
	}

	@Override
	public List<Vehicule> rechercherTarifSuperieurOuEgalA(BigDecimal tarif) {
		return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
	}

	@Override
	public List<Vehicule> rechercherParMarqueEtStatut(String marque, StatutVehicule statut) {
		return vehiculeRepository.findByMarqueAndStatut(marque, statut);
	}

	@Override
	public List<Vehicule> rechercherParCategories(List<CategorieVehicule> categories) {
		return vehiculeRepository.findByCategorieIn(categories);
	}

	@Override
	public List<Vehicule> rechercherParMarqueEtTarifInferieurA(String marque, BigDecimal tarif) {
		return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
	}

	@Override
	public List<Vehicule> rechercherDisponiblesParTarifCroissant() {
		return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
	}

	@Override
	public List<Vehicule> listerParTarifDecroissant() {
		return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
	}

	@Override
	public List<VehiculeDTO> getVehiculesByAgence(Long idAgence) {
		return vehiculeRepository.getVehiculesByAgence(idAgence).stream()
				.map(VehiculeDTO::from)
				.toList();
	}

    @Scheduled(initialDelay = 5000 , fixedRate = 60000)
    @Override
    public void actualiserEtatVehicules(){
        List<Vehicule> ListeV =  vehiculeRepository.findAll();

        System.out.println("le nombre des vehicules" +  ListeV.size());

        System.out.println("Date et heure : "
                + LocalDateTime.now(ZoneId.of("Africa/Tunis"))
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        System.out.println("=============================");

    }

    @Override
    @Scheduled(cron = "0 0 9 * * MON", zone = "Africa/Tunis")
    public void genererRapportVehicules() {
        // Récupérer tous les véhicules
        List<Vehicule> vehicules = vehiculeRepository.findAll();

        // Calculer le nombre total
        int total = vehicules.size();

        // Générer le rapport
        System.out.println("===== RAPPORT HEBDOMADAIRE =====");

        System.out.println("Nombre total de véhicules : " + total);

        System.out.println("Date et heure de génération : "
                + LocalDateTime.now(ZoneId.of("Africa/Tunis"))
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));

        System.out.println("================================");
    }
}
