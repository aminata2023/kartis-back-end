package com.example.paiement.de.ticket.dto.request;


import lombok.Data;

@Data
public class PaiementRequest {
   
    private String numero_voyage;
    private Long nbre_place;

    
}
