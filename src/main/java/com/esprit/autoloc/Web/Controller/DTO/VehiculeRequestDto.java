package com.esprit.autoloc.Web.Controller.DTO;

import com.esprit.autoloc.domain.CategorieVehicule;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class VehiculeRequestDto {

    @NotBlank(message = "immatriculation not blank")
    @Size(min = 1, max = 9, message = "Verifie la taille de l'immatriculation")
    private String immatriculation;

    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
}