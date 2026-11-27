package com.esprit.autoloc.Web.Controller.DTO;

import com.esprit.autoloc.domain.Equipement;
import com.esprit.autoloc.service.IEquipementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "Equipement", description = "Gestion des équipements")
@RestController
@RequestMapping("/equipements")
@AllArgsConstructor
public class EquipementRestController {

    private final IEquipementService equipementService;

    @Operation(summary = "Ajouter un équipement")
    @PostMapping("/ajouter")
    public Equipement ajouterEquipement(@RequestBody Equipement equipement) {
        equipement.setIdEquipement(null);
        return equipementService.ajouterEquipement(equipement);
    }

    @Operation(summary = "Récupérer tous les équipements")
    @GetMapping("/afficher")
    public List<Equipement> afficherTousLesEquipements() {
        return equipementService.afficherTousLesEquipements();
    }

    @Operation(summary = "Récupérer un équipement par id")
    @GetMapping("/afficher/{id}")
    public Equipement afficherEquipementParId(@PathVariable Long id) {
        return equipementService.afficherEquipementParId(id);
    }

    @Operation(summary = "Modifier un équipement")
    @PutMapping("/modifier/{id}")
    public Equipement modifierEquipement(@PathVariable Long id, @RequestBody Equipement equipementDetails) {
        return equipementService.modifierEquipement(id, equipementDetails);
    }

    @Operation(summary = "Supprimer un équipement")
    @DeleteMapping("/supprimer/{id}")
    public void supprimerEquipement(@PathVariable Long id) {
        equipementService.supprimerEquipement(id);
    }
}