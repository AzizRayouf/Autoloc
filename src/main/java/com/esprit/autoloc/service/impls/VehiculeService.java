package com.esprit.autoloc.service.impls;

import com.esprit.autoloc.Web.Controller.DTO.VehiculeRequestDto;
import com.esprit.autoloc.domain.*;
import com.esprit.autoloc.Web.Controller.DTO.VehiculeDto;
import com.esprit.autoloc.Web.Controller.DTO.VehiculeMapper;
import com.esprit.autoloc.repository.IAgenceRepository;
import com.esprit.autoloc.repository.IEquipementRepository;
import com.esprit.autoloc.repository.IVehiculeRepository;
import com.esprit.autoloc.service.IVehiculeService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.scheduling.annotation.Scheduled;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class VehiculeService implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    // --- CRUD ---

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        vehicule.setIdVehicule(null); // Force la création même si Swagger envoie id = 0
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> afficherTousLesVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule afficherVehiculeParId(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public Vehicule modifierVehicule(Long id, Vehicule vehiculeDetails) {
        Vehicule existant = vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Véhicule introuvable"));
        existant.setImmatriculation(vehiculeDetails.getImmatriculation());
        existant.setMarque(vehiculeDetails.getMarque());
        existant.setModele(vehiculeDetails.getModele());
        existant.setCategorie(vehiculeDetails.getCategorie());
        existant.setTarifJournalier(vehiculeDetails.getTarifJournalier());
        existant.setStatut(vehiculeDetails.getStatut());
        return vehiculeRepository.save(existant);
    }

    @Override
    public void supprimerVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    // --- AFFECTATIONS & DÉSAFFECTATIONS ---

    @Override
    @Transactional
    public Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Véhicule introuvable"));
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable"));

        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule unassignVehiculeFromAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Véhicule introuvable"));

        if (vehicule.getAgence() == null || !idAgence.equals(vehicule.getAgence().getIdAgence())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Affectation véhicule-agence introuvable");
        }

        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule assignEquipementToVehicule(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Véhicule introuvable"));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Équipement introuvable"));

        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new ArrayList<>());
        }
        if (vehicule.getEquipements().stream().noneMatch(e -> idEquipement.equals(e.getIdEquipement()))) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule unassignEquipementFromVehicule(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Véhicule introuvable"));

        if (vehicule.getEquipements() == null ||
                !vehicule.getEquipements().removeIf(e -> idEquipement.equals(e.getIdEquipement()))) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Affectation véhicule-équipement introuvable");
        }
        return vehiculeRepository.save(vehicule);
    }

    // --- CRÉATION + AFFECTATION ---

    @Override
    @Transactional
    public Vehicule ajouterEtAffecterVehiculeAAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable"));

        vehicule.setIdVehicule(null); // Force la création
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    @Transactional
    public Vehicule ajouterVehiculeAvecEquipementEtAffecterAAgence(Vehicule vehicule, Long idEquipement, Long idAgence) {
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable"));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Équipement introuvable"));

        vehicule.setIdVehicule(null); // Force la création
        vehicule.setAgence(agence);

        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new ArrayList<>());
        }
        vehicule.getEquipements().add(equipement);

        return vehiculeRepository.save(vehicule);
    }

    // --- DTO (via MapStruct) ---

    @Override
    public VehiculeDto toDto(Vehicule vehicule) {
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    public VehiculeDto getVehiculeDtoById(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Véhicule introuvable"));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    public Vehicule create(VehiculeRequestDto vehiculeRequestDto) {
        Vehicule vehicule = vehiculeMapper.toEntity(vehiculeRequestDto);
        vehicule.setStatut(StatutVehicule.DISPONIBLE); // Statut mis par défaut !
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> getVehiculeByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getVehiculeByCategorieAndTarifJournalier(CategorieVehicule categorie, BigDecimal min, BigDecimal max) {
        return vehiculeRepository.findByCategorieAndTarifJournalierBetween(categorie, min, max);
    }

    @Override
    public List<Vehicule> getVehiculeByCategorieAndAgenceName(CategorieVehicule categorie, String nomAgence) {
        // Appel de la méthode @Query JPQL
        return vehiculeRepository.findByCategorieAndAgenceNameWithQuery(categorie, nomAgence);
    }
    @Override
    @Scheduled(fixedRate = 15000) // Se lance toutes les 15 secondes
    public void alert() {
        log.info("alert");
    }

}