package tn.esprit.autolocapi.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientResponseDto {
    Long id;
    String nom;
    String prenom ;
    String telephone;
    public ClientResponseDto(Long id, String nom, String prenom, String telephone) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
    }
}
