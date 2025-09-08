package com.example.paiement.de.ticket.dto.request;


import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class CompagnieRequest {
    private String nomCompagnie;
    private Long gare;  // ID de la gare
}