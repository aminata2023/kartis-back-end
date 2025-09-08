package com.example.paiement.de.ticket.dto;

import com.example.paiement.de.ticket.entity.Gare;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GareDto {
    private String nomGare;
    private String nom_ville;
    private String nom_commune;
    private String nom_quartier ;  
    private String Administrateur_gare;   // ID de l'utilisateur
    private String nom_compagnie;

        public  static GareDto fromEntityGare(Gare gare){
        return GareDto.builder()
                .nom_ville(gare.getVille().getNom_Ville())
               .nom_commune(gare.getVille().getNom_Commune())
               .nom_quartier(gare.getVille().getNom_quartier())
               .nomGare(gare.getNom_gare())
               .Administrateur_gare(gare.getUser().getFirstname())
               .nom_compagnie(gare.getNom_compagnie())

                .build();
    }
}
