package com.esprit.autoloc.repository;

import com.esprit.autoloc.domain.CategorieVehicule;
import com.esprit.autoloc.domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // 1. Keywords (Requêtes dérivées)
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    List<Vehicule> findByCategorieAndAgence_Nom(CategorieVehicule categorie, String nomAgence);

    // 2. JPQL (@Query)
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE v.categorie = :categorie AND a.nom = :nomAgence")
    List<Vehicule> findByCategorieAndAgenceNameWithQuery(
            @Param("categorie") CategorieVehicule categorie,
            @Param("nomAgence") String nomAgence
    );
}