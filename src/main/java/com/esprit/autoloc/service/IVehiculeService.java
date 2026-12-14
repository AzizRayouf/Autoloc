package com.esprit.autoloc.service;

import com.esprit.autoloc.Web.Controller.DTO.VehiculeRequestDto;
import com.esprit.autoloc.domain.CategorieVehicule;
import com.esprit.autoloc.domain.Vehicule;
import com.esprit.autoloc.Web.Controller.DTO.VehiculeDto;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    // CRUD de base
    Vehicule ajouterVehicule(Vehicule vehicule);
    List<Vehicule> afficherTousLesVehicules();
    Vehicule afficherVehiculeParId(Long id);
    Vehicule modifierVehicule(Long id, Vehicule vehiculeDetails);
    void supprimerVehicule(Long id);

    // Affectations & Désaffectations
    Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence);
    Vehicule unassignVehiculeFromAgence(Long idVehicule, Long idAgence);
    Vehicule assignEquipementToVehicule(Long idVehicule, Long idEquipement);
    Vehicule unassignEquipementFromVehicule(Long idVehicule, Long idEquipement);

    // Création + Affectation en une fois
    Vehicule ajouterEtAffecterVehiculeAAgence(Vehicule vehicule, Long idAgence);
    Vehicule ajouterVehiculeAvecEquipementEtAffecterAAgence(Vehicule vehicule, Long idEquipement, Long idAgence);

    // DTO (MapStruct)
    VehiculeDto toDto(Vehicule vehicule);
    VehiculeDto getVehiculeDtoById(Long id);

    Vehicule create(VehiculeRequestDto vehiculeRequestDto);
    List<Vehicule> getVehiculeByCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculeByCategorieAndTarifJournalier(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    List<Vehicule> getVehiculeByCategorieAndAgenceName(CategorieVehicule categorie, String nomAgence);

    void alert();
}