package tn.esprit.autolocapi.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autolocapi.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

import tn.esprit.autolocapi.dto.ReservationResponseDto;
public interface ReservationRepository extends JpaRepository<Reservation,Long> {
	List<Reservation> findByDateDebutAfter(LocalDate dateDebut);

	List<Reservation> findByDateFinBefore(LocalDate dateFin);

	@Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
	List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

	@Query("SELECT r.client.idClient, COUNT(r) FROM Reservation r GROUP BY r.client.idClient")
	List<Object[]> countReservationsByClient();

    @Query("""
    SELECT new tn.esprit.autolocapi.dto.ReservationResponseDto(
        r.idReservation,
        r.dateDebut,
        r.dateFin,
        r.statut,
        c.nom,
        c.prenom,
        v.immatriculation,
        v.marque,
        v.modele
    )
    FROM Reservation r
    JOIN r.client c
    JOIN r.vehicule v
""")
    List<ReservationResponseDto> getAllReservationsWithClientAndVehicleDetails();

    @Query("""
SELECT new tn.esprit.autolocapi.dto.ReservationResponseDto(
        r.idReservation,
        r.dateDebut,
        r.dateFin,
        r.statut,
        c.nom,
        c.prenom,
        v.immatriculation,
        v.marque,
        v.modele
    )
    FROM Reservation r
    JOIN r.client c
    JOIN r.vehicule v
    where c.idClient = :idClient
""")
    List<ReservationResponseDto> getAllReservationsByClient(@Param("idClient") Long idClient);
}
