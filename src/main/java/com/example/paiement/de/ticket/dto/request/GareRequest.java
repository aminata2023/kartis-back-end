package com.example.paiement.de.ticket.dto.request;

import org.apache.catalina.User;

import lombok.Data;

@Data
public class GareRequest {
    private String nomGare;
    private String nomCompagnie;
    private Long ville;  // ID de la ville
    private Long iduser;   // ID de l'utilisateur
    private User user;
}
