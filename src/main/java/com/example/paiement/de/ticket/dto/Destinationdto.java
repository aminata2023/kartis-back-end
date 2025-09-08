package com.example.paiement.de.ticket.dto;


import com.example.paiement.de.ticket.entity.Destination;

import lombok.Builder;
import lombok.Data;
@Data
@Builder
public class Destinationdto {



    private String VilleDepart;
    private String VilleArrivee;
   


    public static Destinationdto fromEntity(Destination destination){
        return Destinationdto.builder()
                .VilleDepart(destination.getVilleDepart().getNom_Ville())
                .VilleArrivee(destination.getVilleArrivee().getNom_Ville())
               
                
                .build();
    }
}
