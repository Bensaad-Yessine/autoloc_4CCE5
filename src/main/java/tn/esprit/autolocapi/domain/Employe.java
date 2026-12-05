package tn.esprit.autolocapi.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.* ;
import org.hibernate.mapping.List;

@Entity
@Table(name="Employe")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employe {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long idEmploye;
    @Column(nullable = false , length = 50)
    private String nom;
    @Column(nullable = false , length = 50)
    private  String prenom;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false , length = 20)
    private RoleEmploye role ;
    @ManyToOne
    @JoinColumn(name = "agence_id")
    @JsonBackReference
    Agence agence ;
}
