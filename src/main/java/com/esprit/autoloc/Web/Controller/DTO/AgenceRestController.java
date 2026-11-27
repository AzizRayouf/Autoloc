package com.esprit.autoloc.Web.Controller.DTO;

import com.esprit.autoloc.domain.Agence;
import com.esprit.autoloc.service.IAgenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "Agence", description = "Gestion des agences")
@RestController
@RequestMapping("/agences")
@AllArgsConstructor
public class AgenceRestController {

    private final IAgenceService agenceService;

    @Operation(summary = "Ajouter une agence")
    @PostMapping("/ajouter")
    public Agence ajouterAgence(@RequestBody Agence agence) {
        agence.setIdAgence(null);
        return agenceService.ajouterAgence(agence);
    }

    @Operation(summary = "Récupérer toutes les agences")
    @GetMapping("/afficher")
    public List<Agence> afficherToutesLesAgences() {
        return agenceService.afficherToutesLesAgences();
    }

    @Operation(summary = "Récupérer une agence par id")
    @GetMapping("/afficher/{id}")
    public Agence afficherAgenceParId(@PathVariable Long id) {
        return agenceService.afficherAgenceParId(id);
    }

    @Operation(summary = "Modifier une agence")
    @PutMapping("/modifier/{id}")
    public Agence modifierAgence(@PathVariable Long id, @RequestBody Agence agenceDetails) {
        return agenceService.modifierAgence(id, agenceDetails);
    }

    @Operation(summary = "Supprimer une agence")
    @DeleteMapping("/supprimer/{id}")
    public void supprimerAgence(@PathVariable Long id) {
        agenceService.supprimerAgence(id);
    }
}