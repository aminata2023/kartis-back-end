package com.example.paiement.de.ticket.service;


import com.example.paiement.de.ticket.dto.VoyageDto;
import com.example.paiement.de.ticket.dto.request.VoyageRequest;
import com.example.paiement.de.ticket.entity.Voyage;

import jakarta.servlet.http.HttpServletRequest;

import java.sql.Date;
import java.util.List;

import org.springframework.http.ResponseEntity;

public interface VoyageService {

   Voyage create(VoyageRequest voyageRequest,HttpServletRequest request);
   public  void AssignerCar(HttpServletRequest request);

   List<VoyageDto> findAll( HttpServletRequest request);

   

    String remove(String numeroVoyage);

     ResponseEntity<?> changerStatut(String numeroVoyage, Long statutId);

    // Optional<Voyage> findByNumeroVoyage(String numeroVoyage);

    //Voyage update(String password);

    public List<VoyageDto> AfficherPourPayerTicket(String villeDepart, String villeArrivee, Date dateDepart);


    public List<VoyageDto> AfficherVoyageJour();
    long getVoyagesSansCarsCount();
   


}
