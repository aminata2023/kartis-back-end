// package com.example.paiement.de.ticket.dto;

// import com.example.paiement.de.ticket.entity.Compagnie;


// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Data;
// import lombok.NoArgsConstructor;

// @Data
// @Builder
// @NoArgsConstructor
// @AllArgsConstructor
// public class CompagnieDto {
//     private String nomCompagnie;
//    // private String code;
//     private String ville;
//     private String quartier;
//     private String commune;
//     private String gare;


//     public  static CompagnieDto fromEntity(Compagnie compagnie){
//         return CompagnieDto.builder()
//                 .nomCompagnie(compagnie.getNomCompagnie())
//                 .commune(compagnie.getGare().getVille().getNom_Commune())
//                 .quartier(compagnie.getGare().getVille().getNom_quartier())
//                 .ville(compagnie.getGare().getVille().getNom_Ville())
//                 .gare(compagnie.getGare().getNom_gare())
//                 /*.vehicule(VehiculeDto.fromEntity(compagnie.getVehicule()))
//                 .ville(VilleDto.fromEntity(compagnie.getVille()))*/
//                //.code(compagnie.)
//                 .build();
//     }


// }
