package tn.esprit.autolocapi.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.domain.Vehicule;
import tn.esprit.autolocapi.service.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;
  @PostMapping("/ajouterVehicule")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }
  @PutMapping("/modifierVehicule")
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping("getVehiculeById/{id}")
    public Vehicule getVehiculeById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @DeleteMapping("deleteVehiculeById/{id}")
    public void supprimerVehiculeById(@PathVariable Long id) {
        vehiculeService.supprimerVehiculeById(id);
    }
    @GetMapping("/getAllVehicules")
    public java.util.List<Vehicule> getAllVehicules() {
        return vehiculeService.getAllVehicules();
    }
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
    @GetMapping("/getVehiculesByMarque")
    public List<Vehicule> getVehiculesByMarque(@RequestParam String marque) {
        return vehiculeService.getVehiculesByMarque(marque);
    }

    @GetMapping("/getVehiculesByCategorie")
    public List<Vehicule> getVehiculesByCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }

    @GetMapping("/getVehiculesByStatut")
    public List<Vehicule> getVehiculesByStatut(@RequestParam StatutVehicule statut) {
        return vehiculeService.getVehiculesByStatut(statut);
    }

    @GetMapping("/getVehiculesByMarqueContaining")
    public List<Vehicule> getVehiculesByMarqueContaining(@RequestParam String marque) {
        return vehiculeService.getVehiculesByMarqueContaining(marque);
    }

    @GetMapping("/getVehiculesByModeleStartingWith")
    public List<Vehicule> getVehiculesByModeleStartingWith(@RequestParam String debut) {
        return vehiculeService.getVehiculesByModeleStartingWith(debut);
    }

    @GetMapping("/getVehiculesTarifSuperieurA")
    public List<Vehicule> getVehiculesTarifSuperieurA(@RequestParam BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurA(tarif);
    }

    @GetMapping("/getVehiculesTarifInferieurA")
    public List<Vehicule> getVehiculesTarifInferieurA(@RequestParam BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifInferieurA(tarif);
    }

    @GetMapping("/getVehiculesTarifSuperieurOuEgalA")
    public List<Vehicule> getVehiculesTarifSuperieurOuEgalA(@RequestParam BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurOuEgalA(tarif);
    }

    @GetMapping("/getVehiculesByMarqueEtStatut")
    public List<Vehicule> getVehiculesByMarqueEtStatut(@RequestParam String marque, @RequestParam StatutVehicule statut) {
        return vehiculeService.getVehiculesByMarqueEtStatut(marque, statut);
    }

    @GetMapping("/getVehiculesSuvOuBerline")
    public List<Vehicule> getVehiculesSuvOuBerline() {
        return vehiculeService.getVehiculesSuvOuBerline();
    }

    @GetMapping("/getVehiculesByMarqueEtTarifInferieurA")
    public List<Vehicule> getVehiculesByMarqueEtTarifInferieurA(@RequestParam String marque, @RequestParam BigDecimal tarif) {
        return vehiculeService.getVehiculesByMarqueEtTarifInferieurA(marque, tarif);
    }

    @GetMapping("/getVehiculesDisponiblesTarifCroissant")
    public List<Vehicule> getVehiculesDisponiblesTarifCroissant() {
        return vehiculeService.getVehiculesDisponiblesTarifCroissant();
    }

    @GetMapping("/getVehiculesTarifDecroissant")
    public List<Vehicule> getVehiculesTarifDecroissant() {

      return vehiculeService.getVehiculesTarifDecroissant();
    }

    @GetMapping("/getVehiculesByAgence")
    public List<Vehicule> getVehiculesByAgence(@RequestParam Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
    @GetMapping("/countVehiculesByAgence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }

}
