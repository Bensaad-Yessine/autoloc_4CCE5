package tn.esprit.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
	List<Vehicule> findByMarque(String marque);

	List<Vehicule> findByCategorie(CategorieVehicule categorie);

	List<Vehicule> findByStatut(StatutVehicule statut);

	List<Vehicule> findByMarqueContainingIgnoreCase(String marque);

	List<Vehicule> findByModeleStartingWith(String prefixe);

	List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

	List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

	List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

	List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

	List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);

	List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

	List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

	List<Vehicule> findAllByOrderByTarifJournalierDesc();

	@Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
	List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

	@Query("SELECT v.agence.idAgence, COUNT(v) FROM Vehicule v GROUP BY v.agence.idAgence")
	List<Object[]> countVehiculesByAgence();
}
