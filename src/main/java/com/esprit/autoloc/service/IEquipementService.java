package com.esprit.autoloc.service;
import com.esprit.autoloc.domain.Equipement;
import java.util.List;

public interface IEquipementService {
    Equipement ajouterEquipement(Equipement equipement);
    List<Equipement> afficherTousLesEquipements();
    Equipement afficherEquipementParId(Long id);
    Equipement modifierEquipement(Long id, Equipement equipementDetails);
    void supprimerEquipement(Long id);
}