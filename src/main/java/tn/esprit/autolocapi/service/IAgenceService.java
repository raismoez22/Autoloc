package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Agence;

import java.util.List;

public interface IAgenceService {
    public Agence ajouterAgence(Agence agence);
    public Agence modifierAgence(Agence agence);
    public Agence getAgenceById(Long id);
    public void supprimerAgenceById(Long id);
    List<Agence> getAllAgences();
    Agence ajouterAgenceEtAffecterVehicules(Agence agence);
    List<Agence> getAgencesByNomEndingWith(String fin);
}
