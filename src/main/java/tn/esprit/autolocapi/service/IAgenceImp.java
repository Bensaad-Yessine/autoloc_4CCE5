package tn.esprit.autolocapi.service;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.repository.AgenceRepository;
import tn.esprit.autolocapi.domain.Agence;
import lombok.AllArgsConstructor;
import tn.esprit.autolocapi.repository.VehiculeRepository;
import tn.esprit.autolocapi.web.dto.VehiculesParAgenceDTO;
import org.springframework.scheduling.annotation.Scheduled;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class IAgenceImp implements IAgenceService {
    /*@Autowired
      private AgenceRepository agenceRepository;
     */
    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;
    @Override
    public Agence ajouterAgence(Agence agence){
        return agenceRepository.save(agence);
    }

    @Override
    public List<Agence> listerAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence ModifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public void supprimerAgence(Long idAgence) {
         agenceRepository.deleteById(idAgence);
    }

    @Override
    public Agence getAgenceById(Long idAgence) {
        return agenceRepository.findById(idAgence).orElse(null);
    }

    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {

        List<Vehicule> vehicules = agence.getVehicules();
        agence.setVehicules(null);
        Agence a = agenceRepository.save(agence);

        for (Vehicule v : vehicules) {
            Vehicule vehicule = vehiculeRepository.findById(v.getIdVehicule()).get();
            vehicule.setAgence(a);
            vehiculeRepository.save(vehicule);
        }
        return a;
    }

    @Override
    public List<Agence> rechercherParVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    @Override
    public List<Agence> rechercherNomSeTerminantPar(String suffixe) {
        return agenceRepository.findByNomEndingWith(suffixe);
    }

    @Override
    public List<VehiculesParAgenceDTO> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence().stream()
                .map(row -> new VehiculesParAgenceDTO(
                        row[0] == null ? null : ((Number) row[0]).longValue(),
                        ((Number) row[1]).longValue()))
                .toList();
    }
    @Override
    @Scheduled(fixedDelay = 120000)
    public void suivreNombreAgences(){
        List<Agence> agences = agenceRepository.findAll();

        // Afficher le résultat
        System.out.println("===== SUIVI DES AGENCES =====");

        System.out.println("Nombre total d'agences : "
                + agences.size());

        System.out.println("Date et heure : "
                + LocalDateTime.now(ZoneId.of("Africa/Tunis"))
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));

        System.out.println("=============================");
    }
}
