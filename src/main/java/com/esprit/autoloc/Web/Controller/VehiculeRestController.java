package com.esprit.autoloc.Web.Controller;

import com.esprit.autoloc.domain.CategorieVehicule;
import com.esprit.autoloc.domain.Vehicule;
import com.esprit.autoloc.Web.Controller.DTO.VehiculeDto;
import com.esprit.autoloc.Web.Controller.DTO.VehiculeRequestDto;
import com.esprit.autoloc.service.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Vehicule", description = "Gestion des véhicules")
@RestController
@RequestMapping("/api/vehicules")
@AllArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    // --- CRUD ---

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping("/ajouter")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @Operation(summary = "Récupérer la liste complète des véhicules")
    @GetMapping("/afficher")
    public List<Vehicule> afficherTousLesVehicules() {
        return vehiculeService.afficherTousLesVehicules();
    }

    @Operation(summary = "Récupérer un véhicule par identifiant")
    @GetMapping("/afficher/{id}")
    public Vehicule afficherVehiculeParId(@PathVariable Long id) {
        return vehiculeService.afficherVehiculeParId(id);
    }

    @Operation(summary = "Modifier un véhicule")
    @PutMapping("/modifier/{id}")
    public Vehicule modifierVehicule(@PathVariable Long id, @RequestBody Vehicule vehiculeDetails) {
        return vehiculeService.modifierVehicule(id, vehiculeDetails);
    }

    @Operation(summary = "Supprimer un véhicule par id")
    @DeleteMapping("/supprimer/{id}")
    public void supprimerVehicule(@PathVariable Long id) {
        vehiculeService.supprimerVehicule(id);
    }

    // --- AFFECTATIONS & DÉSAFFECTATIONS ---

    @Operation(summary = "Affecter un véhicule à une agence")
    @PutMapping("/{idVehicule}/agences/{idAgence}")
    public Vehicule assignVehiculeToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.assignVehiculeToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Retirer un véhicule d'une agence")
    @DeleteMapping("/{idVehicule}/agences/{idAgence}")
    public Vehicule unassignVehiculeFromAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.unassignVehiculeFromAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule assignEquipementToVehicule(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.assignEquipementToVehicule(idVehicule, idEquipement);
    }

    @Operation(summary = "Retirer un équipement d'un véhicule")
    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule unassignEquipementFromVehicule(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.unassignEquipementFromVehicule(idVehicule, idEquipement);
    }

    // --- CRÉATION + AFFECTATION ---

    @Operation(summary = "Créer un véhicule et l'affecter à une agence")
    @PostMapping("/agences/{idAgence}")
    public Vehicule ajouterEtAffecter(@RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return vehiculeService.ajouterEtAffecterVehiculeAAgence(vehicule, idAgence);
    }

    @Operation(summary = "Créer un véhicule avec un équipement et l'affecter à une agence")
    @PostMapping("/equipements/{idEquipement}/agences/{idAgence}")
    public Vehicule ajouterAvecEquipementEtAffecter(
            @RequestBody Vehicule vehicule,
            @PathVariable Long idEquipement,
            @PathVariable Long idAgence) {
        return vehiculeService.ajouterVehiculeAvecEquipementEtAffecterAAgence(vehicule, idEquipement, idAgence);
    }

    // --- ROUTES DTO ---

    @Operation(summary = "Lister les véhicules sous forme de DTO")
    @GetMapping("/dto")
    public List<VehiculeDto> getAllVehiculesDto() {
        return vehiculeService.afficherTousLesVehicules()
                .stream()
                .map(vehiculeService::toDto)
                .toList();
    }

    @Operation(summary = "Lire un véhicule sous forme de DTO par id")
    @GetMapping("/{id}/dto")
    public VehiculeDto getVehiculeDtoById(@PathVariable Long id) {
        return vehiculeService.getVehiculeDtoById(id);
    }

    // --- ATELIER 9 : VALIDATION DTO + KEYWORDS & JPQL ---

    @Operation(summary = "Ajouter un véhicule (via RequestDTO avec validation)")
    @PostMapping("/dto")
    public Vehicule createVehicle(@Valid @RequestBody VehiculeRequestDto vehiculeRequestDto) {
        return vehiculeService.create(vehiculeRequestDto);
    }

    @Operation(summary = "Filtrer par catégorie")
    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> getVehiculeByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculeByCategorie(categorie);
    }

    @Operation(summary = "Filtrer par catégorie et tarif journalier")
    @GetMapping("/categorie/{categorie}/{min}/{max}")
    public List<Vehicule> getVehiculeByCategorieAndTarifJournalier(
            @PathVariable CategorieVehicule categorie,
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max) {
        return vehiculeService.getVehiculeByCategorieAndTarifJournalier(categorie, min, max);
    }

    @Operation(summary = "Filtrer par catégorie et nom d'agence (JPQL)")
    @GetMapping("/categorie/{categorie}/{nomAgence}")
    public List<Vehicule> getVehiculeByCategorieAndAgenceName(
            @PathVariable CategorieVehicule categorie,
            @PathVariable String nomAgence) {
        return vehiculeService.getVehiculeByCategorieAndAgenceName(categorie, nomAgence);
    }
}