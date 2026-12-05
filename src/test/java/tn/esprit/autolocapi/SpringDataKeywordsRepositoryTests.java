package tn.esprit.autolocapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.repository.AgenceRepository;
import tn.esprit.autolocapi.repository.MaintenanceRepository;
import tn.esprit.autolocapi.repository.ReservationRepository;
import tn.esprit.autolocapi.repository.VehiculeRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class SpringDataKeywordsRepositoryTests {

    @Autowired
    private VehiculeRepository vehiculeRepository;

    @Autowired
    private AgenceRepository agenceRepository;

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    @Test
    void findsVehiclesByExactBrand() {
        assertEquals(3, vehiculeRepository.findByMarque("Peugeot").size());
    }

    @Test
    void findsVehiclesByCategory() {
        assertEquals(3, vehiculeRepository.findByCategorie(CategorieVehicule.SUV).size());
    }

    @Test
    void findsVehiclesByAvailableStatus() {
        assertEquals(5, vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE).size());
    }

    @Test
    void findsAgenciesByCity() {
        assertEquals(1, agenceRepository.findByVille("Tunis").size());
    }

    @Test
    void findsVehiclesContainingBrandIgnoringCase() {
        assertEquals(3, vehiculeRepository.findByMarqueContainingIgnoreCase("eUg").size());
    }

    @Test
    void findsVehiclesByModelPrefix() {
        assertEquals(1, vehiculeRepository.findByModeleStartingWith("20").size());
    }

    @Test
    void findsAgenciesByNameSuffix() {
        assertEquals(2, agenceRepository.findByNomEndingWith("Tunis").size());
    }

    @Test
    void findsVehiclesAboveTariff() {
        assertEquals(3, vehiculeRepository.findByTarifJournalierGreaterThan(new BigDecimal("100")).size());
    }

    @Test
    void findsVehiclesBelowTariff() {
        assertEquals(2, vehiculeRepository.findByTarifJournalierLessThan(new BigDecimal("50")).size());
    }

    @Test
    void findsVehiclesAtOrAboveTariff() {
        assertEquals(5, vehiculeRepository.findByTarifJournalierGreaterThanEqual(new BigDecimal("80")).size());
    }

    @Test
    void findsAvailableVehiclesByBrand() {
        assertEquals(3, vehiculeRepository.findByMarqueAndStatut("Peugeot", StatutVehicule.DISPONIBLE).size());
    }

    @Test
    void findsVehiclesInEitherCategory() {
        assertEquals(6, vehiculeRepository.findByCategorieIn(
                List.of(CategorieVehicule.SUV, CategorieVehicule.BERLINE)).size());
    }

    @Test
    void findsVehiclesByBrandBelowTariff() {
        assertEquals(2, vehiculeRepository.findByMarqueAndTarifJournalierLessThan(
                "Peugeot", new BigDecimal("100")).size());
    }

    @Test
    void findsReservationsStartingAfterDate() {
        assertEquals(4, reservationRepository.findByDateDebutAfter(LocalDate.parse("2026-01-01")).size());
    }

    @Test
    void findsReservationsEndingBeforeDate() {
        assertEquals(2, reservationRepository.findByDateFinBefore(LocalDate.parse("2026-03-01")).size());
    }

    @Test
    void findsMaintenancesEndingBetweenDates() {
        assertEquals(1, maintenanceRepository.findByDateFinBetween(
                LocalDate.parse("2026-01-01"), LocalDate.parse("2026-02-01")).size());
    }

    @Test
    void sortsAvailableVehiclesByTariffAscending() {
        var vehicles = vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);

        assertEquals(5, vehicles.size());
        assertEquals(new BigDecimal("45.00"), vehicles.get(0).getTarifJournalier());
    }

    @Test
    void sortsAllVehiclesByTariffDescending() {
        var vehicles = vehiculeRepository.findAllByOrderByTarifJournalierDesc();

        assertEquals(8, vehicles.size());
        assertEquals(new BigDecimal("150.00"), vehicles.get(0).getTarifJournalier());
        assertEquals(new BigDecimal("120.00"), vehicles.get(1).getTarifJournalier());
    }

    @Test
    void findsVehiclesByAgencyUsingJpql() {
        assertEquals(3, vehiculeRepository.getVehiculesByAgence(1L).size());
    }

    @Test
    void findsReservationsByClientUsingJpql() {
        assertEquals(2, reservationRepository.getReservationsByClient(2L).size());
    }

    @Test
    void countsVehiclesByAgencyUsingJpql() {
        var counts = vehiculeRepository.countVehiculesByAgence();

        assertEquals(3, counts.size());
        assertEquals(3L, countForId(counts, 1L));
        assertEquals(2L, countForId(counts, 3L));
    }

    @Test
    void countsReservationsByClientUsingJpql() {
        var counts = reservationRepository.countReservationsByClient();

        assertEquals(2, counts.size());
        assertEquals(3L, countForId(counts, 1L));
        assertEquals(2L, countForId(counts, 2L));
    }

    private long countForId(List<Object[]> rows, long id) {
        return rows.stream()
                .filter(row -> ((Number) row[0]).longValue() == id)
                .map(row -> ((Number) row[1]).longValue())
                .findFirst()
                .orElseThrow();
    }
}