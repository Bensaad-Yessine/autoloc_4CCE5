package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Agence;
import tn.esprit.autolocapi.web.dto.VehiculesParAgenceDTO;

import java.util.List;

public interface IAgenceService {
    public Agence ajouterAgence(Agence agence);
    public List<Agence> listerAgences();
    public Agence ModifierAgence(Agence agence);
    public void supprimerAgence(Long idAgence);
    public Agence getAgenceById(Long idAgence);
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence);

    List<Agence> rechercherParVille(String ville);
    List<Agence> rechercherNomSeTerminantPar(String suffixe);
    List<VehiculesParAgenceDTO> countVehiculesByAgence();

    public void suivreNombreAgences();
}
