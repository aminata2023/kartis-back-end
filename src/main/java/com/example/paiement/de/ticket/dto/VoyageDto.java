package com.example.paiement.de.ticket.dto;

import java.time.LocalTime;
import java.util.Date;

import com.example.paiement.de.ticket.entity.Voyage;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VoyageDto {

    private String numeroVoyage;
    private Long tarif;
    private Date dateDepart;
    private LocalTime heureDepart;  // Correction du nom de variable pour correspondre au style Java
    private String villeDepart;
    private String villeArrivee;
    
    // private String nomCompagnie;  // Correction du nom de la propriété pour correspondre à la convention Java
        
    private String nomGare;       // Correction du nom de la propriété pour correspondre à la convention Java

    public static VoyageDto fromEntity(Voyage voyage) {
        return VoyageDto.builder()
                .numeroVoyage(voyage.getNumeroVoyage())
                .tarif(voyage.getTarif())
                .dateDepart(voyage.getDateDepart())
                .heureDepart(voyage.getHeure_depart())
                .villeDepart(voyage.getDestination().getVilleDepart().getNom_Ville())
                .villeArrivee(voyage.getDestination().getVilleArrivee().getNom_Ville())
               
                // .nomCompagnie(voyage.getCompagnie().getNomCompagnie())
                .nomGare(voyage.getGare().getNom_gare())
                // .nbrePlace(voyage.getCar() != null ? voyage.getCar().getNbre_place() : null) // Vérification pour éviter NullPointerException
                // .nom_gestionnaire(voyage.getUsers().getFirstname())
                .build();
    }
    
}
