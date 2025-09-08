package com.example.paiement.de.ticket.dto;


import com.example.paiement.de.ticket.entity.Paiement;

import com.example.paiement.de.ticket.entity.StatutPaiementEnum;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InfoPaiementDTO {

     private Long montant;
     private String numeroPaiement;
     private StatutPaiementEnum statut_paiement;
     private String numeroVoyage;
     private Long tarifVoyage;
     private String nom_client;
   

    private Long nbre_place;
    private Boolean  scann;



    public static InfoPaiementDTO fromEntityPaiement(Paiement paiement){
        return InfoPaiementDTO.builder()
                .montant(paiement.getMontant())  
                .numeroPaiement(paiement.getNumero())
                .statut_paiement(paiement.getStatutpaiement().getLibelle())
                .numeroVoyage(paiement.getVoyage().getNumeroVoyage())
                .tarifVoyage(paiement.getVoyage().getTarif())
                .nom_client(paiement.getUser().getFirstname())
              
                .nbre_place(paiement.getNbre_place())
                .scann(paiement.getScann())
              
                
                .build();
    }
}
