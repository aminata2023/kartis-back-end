package com.example.paiement.de.ticket.dto;


import com.example.paiement.de.ticket.entity.Ville;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VilleDto {

    private String nomVille;
    private String nomCommune;
    private String nomQuartier;


    public static VilleDto fromEntity(Ville ville){
        return VilleDto.builder()
                .nomVille(ville.getNom_Ville())
                .nomCommune(ville.getNom_Commune())
                .nomQuartier(ville.getNom_quartier())
                
                .build();
    }
}
