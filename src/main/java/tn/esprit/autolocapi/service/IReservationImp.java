package tn.esprit.autolocapi.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.mapper.ReservationMapper;
import tn.esprit.autolocapi.repository.ReservationRepository;
import tn.esprit.autolocapi.web.dto.ReservationDTO;
import tn.esprit.autolocapi.web.dto.ReservationsParClientDTO;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class IReservationImp implements IReservationService{
	private final ReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

	@Override
	public Reservation ajouterReservation(Reservation reservation) {
		return reservationRepository.save(reservation);
	}

	@Override
	public List<Reservation> listerReservations() {
		return reservationRepository.findAll();
	}

	@Override
	public Reservation modifierReservation(Reservation reservation) {
		return reservationRepository.save(reservation);
	}

	@Override
	public void supprimerReservation(Long idReservation) {
		reservationRepository.deleteById(idReservation);
	}

	@Override
	public Reservation getReservationById(Long idReservation) {
		return reservationRepository.findById(idReservation).orElse(null);
	}

	@Override
	public List<Reservation> rechercherDebutApres(LocalDate dateDebut) {
		return reservationRepository.findByDateDebutAfter(dateDebut);
	}

	@Override
	public List<Reservation> rechercherFinAvant(LocalDate dateFin) {
		return reservationRepository.findByDateFinBefore(dateFin);
	}

	@Override
	public List<ReservationDTO> getReservationsByClient(Long idClient) {
		return reservationRepository.getReservationsByClient(idClient).stream()
				.map(ReservationDTO::from)
				.toList();
	}

    @Override
    public List<ReservationResponseDto> getAllReservationByDetails() {
        return reservationRepository.getAllReservationsWithClientAndVehicleDetails();
    }

    @Override
    public List<ReservationResponseDto> getReservationsByClientDetailed(Long idClient) {
        return reservationRepository.getAllReservationsByClient(idClient);
    }

}
