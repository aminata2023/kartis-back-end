package com.example.paiement.de.ticket.dto.request;

import java.util.List;

import lombok.Data;

@Data
public class CarRequest {
    private String num_car;
    private String imma_car;
    private String nom_chauffeur;
    private Long nbre_place;
    private List<String> num_siege;
 
   
    
}
