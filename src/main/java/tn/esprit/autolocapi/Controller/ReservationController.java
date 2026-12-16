package tn.esprit.autolocapi.Controller;

import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.service.IReservationService;
import tn.esprit.autolocapi.web.dto.ReservationDTO;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping({"/Reservation", "/api/reservations"})
@AllArgsConstructor
@Tag(name = "Réservations", description = "Recherches de réservations par dates")
public class ReservationController {
    private final IReservationService reservationService;

    @PostMapping("/add")
    public Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @PutMapping("/update")
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteReservation(@PathVariable Long id) {
        reservationService.supprimerReservation(id);
    }

    @GetMapping("/{id}")
    public Reservation getReservation(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    @GetMapping("/all")
    public List<Reservation> getAllReservations() {
        return reservationService.listerReservations();
    }

    @GetMapping("/debut-apres")
    @Operation(summary = "Rechercher les réservations débutant après une date")
    public List<Reservation> rechercherDebutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.rechercherDebutApres(date);
    }

    @GetMapping("/fin-avant")
    @Operation(summary = "Rechercher les réservations se terminant avant une date")
    public List<Reservation> rechercherFinAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.rechercherFinAvant(date);
    }

    @GetMapping("/client/{idClient}")
    @Operation(summary = "Lister les réservations d'un client")
    public List<ReservationDTO> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @GetMapping("/api/reservations")
    @Operation(summary = "Listere tous les réservations avec les détails du client et du véhicule " )
    public List<ReservationResponseDto> getAllReservationsWithDetails() {
        return reservationService.getAllReservationByDetails();
    }
    @GetMapping("/api/reservations/client/{idClient}")
    @Operation(summary = "Lister les réservations d'un client avec les détails du client et du véhicule")
    public List<ReservationResponseDto> getAllReservationDetailesByClient(@PathVariable Long idClient){
        return reservationService.getReservationsByClientDetailed(idClient);
    }
}