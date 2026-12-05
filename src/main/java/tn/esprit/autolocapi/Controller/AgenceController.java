package tn.esprit.autolocapi.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.service.IAgenceService;
import tn.esprit.autolocapi.web.dto.VehiculesParAgenceDTO;

import java.util.List;

@RestController
@RequestMapping({"/Agence", "/api/agences"})
@AllArgsConstructor
@Tag(name="gestion de agences", description = "Crud")
public class AgenceController {
    private final IAgenceService agenceService;
    @Operation(summary = "Ajouter une agence", description = "Cette méthode permet d'ajouter une agence")
    @PostMapping("/add")
    public Agence addAgence(@RequestBody Agence agence) {
        return agenceService.ajouterAgence(agence);
    }
    @PutMapping("/update")
    public Agence updateAgence(@RequestBody Agence agence) {
        return agenceService.ModifierAgence(agence);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteAgence(@PathVariable Long id) {
        agenceService.supprimerAgence(id);
    }

    @GetMapping("/{id}")
    public Agence getAgence(@PathVariable Long id) {
        return agenceService.getAgenceById(id);
    }

    @GetMapping("/all")
    public List<Agence> getAllAgence() {
        return agenceService.listerAgences();
    }
    @PostMapping("/ajouterAgenceEtAffecterVehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody Agence agence) {
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }

    @GetMapping("/ville")
    @Operation(summary = "Rechercher les agences par ville")
    public List<Agence> rechercherParVille(@RequestParam String ville) {
        return agenceService.rechercherParVille(ville);
    }

    @GetMapping("/nom/termine-par")
    @Operation(summary = "Rechercher les agences dont le nom se termine par un texte")
    public List<Agence> rechercherNomSeTerminantPar(@RequestParam String suffixe) {
        return agenceService.rechercherNomSeTerminantPar(suffixe);
    }

    @GetMapping("/vehicules/count")
    @Operation(summary = "Compter les véhicules par agence")
    public List<VehiculesParAgenceDTO> countVehiculesByAgence() {
        return agenceService.countVehiculesByAgence();
    }
}
