package tn.esprit.autolocapi.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "agence")
@NoArgsConstructor
@AllArgsConstructor
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAgence ;
    @Column(nullable = false , length = 50)
    private String nom  ;
    @Column(nullable = false , length = 50)
    private String ville ;
    @Column(nullable = false , length = 50)
    private String adresse ;
    @Column(nullable = false , length = 50)
    private String telephone ;

    @OneToMany(mappedBy = "agence",cascade = CascadeType.ALL)
    @JsonManagedReference
    List<Employe> employes ;
    @OneToMany(mappedBy = "agence",cascade = CascadeType.ALL)
    List<Vehicule> Vehicules ;

}
