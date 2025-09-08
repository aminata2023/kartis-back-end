package com.example.paiement.de.ticket.dto.request;
import lombok.Data;
import java.sql.Date;

@Data
public class PasserReservationRequest {
    private String villeDepart;
    private String villeArrivee;
    private Date dateDepart;

}
