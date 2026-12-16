package tn.esprit.autolocapi.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.domain.Client;
import tn.esprit.autolocapi.domain.Vehicule;


@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(source = "client.nom", target = "nom")
    @Mapping(source = "client.prenom", target = "prenom")

    @Mapping(source = "vehicule.marque", target = "marque")
    @Mapping(source = "vehicule.modele", target = "modele")
    @Mapping(source = "vehicule.immatriculation",
            target = "immatriculation")
    ReservationResponseDto toDto(Reservation reservation);


}
