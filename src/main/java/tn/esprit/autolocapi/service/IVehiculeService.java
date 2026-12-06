package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
public Vehicule ajouterVehicule(Vehicule vehicule);
public Vehicule modifierVehicule(Vehicule vehicule);
public Vehicule getVehiculeById(Long id);
public void supprimerVehiculeById(Long id);
List<Vehicule> getAllVehicules();
Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
List<Vehicule> getVehiculesByMarque(String marque);
List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);
List<Vehicule> getVehiculesByStatut(StatutVehicule statut);
List<Vehicule> getVehiculesByMarqueContaining(String marque);
List<Vehicule> getVehiculesByModeleStartingWith(String debut);
List<Vehicule> getVehiculesTarifSuperieurA(BigDecimal tarif);
List<Vehicule> getVehiculesTarifInferieurA(BigDecimal tarif);
List<Vehicule> getVehiculesTarifSuperieurOuEgalA(BigDecimal tarif);
List<Vehicule> getVehiculesByMarqueEtStatut(String marque, StatutVehicule statut);
List<Vehicule> getVehiculesSuvOuBerline();
List<Vehicule> getVehiculesByMarqueEtTarifInferieurA(String marque, BigDecimal tarif);
List<Vehicule> getVehiculesDisponiblesTarifCroissant();
List<Vehicule> getVehiculesTarifDecroissant();
List<Vehicule> getVehiculesByAgence(Long idAgence);
List<Object[]> countVehiculesByAgence();
}

