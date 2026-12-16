package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.web.dto.ReservationDTO;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
	Reservation ajouterReservation(Reservation reservation);
	List<Reservation> listerReservations();
	Reservation modifierReservation(Reservation reservation);
	void supprimerReservation(Long idReservation);
	Reservation getReservationById(Long idReservation);
	List<Reservation> rechercherDebutApres(LocalDate dateDebut);
	List<Reservation> rechercherFinAvant(LocalDate dateFin);
	List<ReservationDTO> getReservationsByClient(Long idClient);
    List<ReservationResponseDto> getAllReservationByDetails();
    List<ReservationResponseDto> getReservationsByClientDetailed(Long idClient);
}
