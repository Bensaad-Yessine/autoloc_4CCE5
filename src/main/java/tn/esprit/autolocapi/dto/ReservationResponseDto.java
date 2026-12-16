package tn.esprit.autolocapi.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autolocapi.domain.StatutReservation;

import java.time.LocalDate;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReservationResponseDto {
    Long idReservation ;
    LocalDate dateDebut;
    LocalDate dateFin;
    StatutReservation statut;
    String nom ;
    String prenom ;
    String immatriculation ;
    String marque ;
    String modele ;
}
