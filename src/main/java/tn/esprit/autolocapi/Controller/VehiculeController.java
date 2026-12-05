package tn.esprit.autolocapi.Controller;

import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.service.IVehiculeService;
import tn.esprit.autolocapi.web.dto.VehiculeDTO;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping({"/Vehicule", "/api/vehicules"})
@AllArgsConstructor
@Tag(name = "Véhicules", description = "Recherches de véhicules par keywords Spring Data JPA")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @PostMapping("/add")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping("/update")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.supprimerVehicule(id);
    }

    @GetMapping("/{id}")
    public Vehicule getVehicule(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @GetMapping("/all")
    public List<Vehicule> getAllVehicules() {
        return vehiculeService.listerVehicules();
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    @GetMapping("/marque")
    @Operation(summary = "Rechercher par marque exacte")
    public List<Vehicule> rechercherParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @GetMapping("/categorie")
    @Operation(summary = "Rechercher par catégorie")
    public List<Vehicule> rechercherParCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @GetMapping("/statut")
    @Operation(summary = "Rechercher par statut")
    public List<Vehicule> rechercherParStatut(@RequestParam StatutVehicule statut) {
        return vehiculeService.rechercherParStatut(statut);
    }

    @GetMapping("/marque/contient")
    @Operation(summary = "Rechercher une marque contenant un texte, sans tenir compte de la casse")
    public List<Vehicule> rechercherMarqueContenant(@RequestParam String texte) {
        return vehiculeService.rechercherMarqueContenant(texte);
    }

    @GetMapping("/modele/commence-par")
    @Operation(summary = "Rechercher un modèle commençant par un préfixe")
    public List<Vehicule> rechercherModeleCommencantPar(@RequestParam String prefixe) {
        return vehiculeService.rechercherModeleCommencantPar(prefixe);
    }

    @GetMapping("/tarif/superieur")
    @Operation(summary = "Rechercher les tarifs supérieurs au seuil")
    public List<Vehicule> rechercherTarifSuperieurA(@RequestParam BigDecimal valeur) {
        return vehiculeService.rechercherTarifSuperieurA(valeur);
    }

    @GetMapping("/tarif/inferieur")
    @Operation(summary = "Rechercher les tarifs inférieurs au seuil")
    public List<Vehicule> rechercherTarifInferieurA(@RequestParam BigDecimal valeur) {
        return vehiculeService.rechercherTarifInferieurA(valeur);
    }

    @GetMapping("/tarif/superieur-ou-egal")
    @Operation(summary = "Rechercher les tarifs supérieurs ou égaux au seuil")
    public List<Vehicule> rechercherTarifSuperieurOuEgalA(@RequestParam BigDecimal valeur) {
        return vehiculeService.rechercherTarifSuperieurOuEgalA(valeur);
    }

    @GetMapping("/marque-et-disponible")
    @Operation(summary = "Rechercher une marque au statut disponible")
    public List<Vehicule> rechercherParMarqueEtDisponible(@RequestParam String marque) {
        return vehiculeService.rechercherParMarqueEtStatut(marque, StatutVehicule.DISPONIBLE);
    }

    @GetMapping("/categorie/une-des")
    @Operation(summary = "Rechercher parmi plusieurs catégories")
    public List<Vehicule> rechercherParCategories(@RequestParam List<CategorieVehicule> categories) {
        return vehiculeService.rechercherParCategories(categories);
    }

    @GetMapping("/marque-et-tarif-inferieur")
    @Operation(summary = "Rechercher une marque sous un tarif plafond")
    public List<Vehicule> rechercherParMarqueEtTarifInferieurA(
            @RequestParam String marque,
            @RequestParam BigDecimal valeur) {
        return vehiculeService.rechercherParMarqueEtTarifInferieurA(marque, valeur);
    }

    @GetMapping("/disponibles/par-tarif-croissant")
    @Operation(summary = "Lister les véhicules disponibles par tarif croissant")
    public List<Vehicule> rechercherDisponiblesParTarifCroissant() {
        return vehiculeService.rechercherDisponiblesParTarifCroissant();
    }

    @GetMapping("/par-tarif-decroissant")
    @Operation(summary = "Lister tous les véhicules par tarif décroissant")
    public List<Vehicule> listerParTarifDecroissant() {
        return vehiculeService.listerParTarifDecroissant();
    }

    @GetMapping("/agence/{idAgence}")
    @Operation(summary = "Lister les véhicules d'une agence")
    public List<VehiculeDTO> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}