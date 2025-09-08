package com.example.paiement.de.ticket.dto;


import com.example.paiement.de.ticket.entity.Paiement;

import com.example.paiement.de.ticket.entity.StatutPaiementEnum;


import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;



@Data
@Builder
public class PaiementDto {

    private String numeroVoyage;
    private Long tarifVoyage;
    private String nomCompagnie;
    private String Nom_gare;
    private String Depart;
    private String Destination;
    private Date dateDepart;
    private LocalTime heureDepart;
    private String numeroBillet;
    private LocalDateTime heure_paiement;
    private Long nbre_place;
    private Long montant;
    private long id_paiement;
    private StatutPaiementEnum statutDuTicket;
    private List<String> sieges_occupe; // Ajout des sièges occupés
    private  Boolean scann ;
    
        // Méthode existante mais modifiée pour accepter une liste de sièges occupés
        public static PaiementDto fromEntityPaiement(Paiement paiement, List<String> siegesOccupes) {
            return PaiementDto.builder()
                    .numeroVoyage(paiement.getVoyage().getNumeroVoyage())
                    .tarifVoyage(paiement.getVoyage().getTarif())
                    .nomCompagnie(paiement.getVoyage().getGare().getNom_compagnie())
                    .Nom_gare(paiement.getVoyage().getGare().getNom_gare())
                    .Depart(paiement.getVoyage().getDestination().getVilleDepart().getNom_Ville())
                    .Destination(paiement.getVoyage().getDestination().getVilleArrivee().getNom_Ville())
                    .dateDepart(paiement.getVoyage().getDateDepart())
                    .heureDepart(paiement.getVoyage().getHeure_depart())
                    .numeroBillet(paiement.getNumero())
                    .heure_paiement(paiement.getCreatedAt())
                    .nbre_place(paiement.getNbre_place())
                    .montant(paiement.getMontant())
                    .id_paiement(paiement.getId_paiement())
                    .statutDuTicket(paiement.getStatutpaiement().getLibelle())
                    .sieges_occupe(siegesOccupes) // Attribuer la liste des sièges occupés ici
                    .scann(paiement.getScann())
                .build();
    }
}
