package com.esprit.autoloc.Web.Controller.DTO;

import com.esprit.autoloc.domain.CategorieVehicule;
import com.esprit.autoloc.domain.StatutVehicule;
import lombok.*;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDto {
    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private StatutVehicule statut;

    private Long idAgence;
    private String nomAgence;
}