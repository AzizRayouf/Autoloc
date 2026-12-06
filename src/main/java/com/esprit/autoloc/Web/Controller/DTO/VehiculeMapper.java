package com.esprit.autoloc.Web.Controller.DTO;

import com.esprit.autoloc.domain.Vehicule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(source = "agence.idAgence", target = "idAgence")
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDto toDto(Vehicule vehicule);

    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "statut", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    Vehicule toEntity(VehiculeRequestDto vehiculeRequestDto);
}