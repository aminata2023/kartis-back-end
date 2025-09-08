package com.example.paiement.de.ticket.service;

import com.example.paiement.de.ticket.dto.ReservationDto;

import com.example.paiement.de.ticket.dto.request.ReservationRequest;
import com.example.paiement.de.ticket.entity.Reservation;


import jakarta.servlet.http.HttpServletRequest;


import java.util.List;
import java.util.Optional;


public interface ReservationService {
//     Reservation create(ReservationRequest reservationRequest);

//    // public void verifier(ReservationRequest reservationRequest);

//    // Versement saveCanal(Canal codeCanal, Long id );
//    Reservation saveVille(Ville NomVille, Long id);


    //public Reservation saveVille(Ville ville, Long id);
    List<Reservation> findAll();

    Optional<Reservation> findByCodeReservation(String codeReservation);

    // Reservation findByVilleDepartAndVilleArrivee(String villeDepart, String villeArrivee);
    // Reservation verifyTransaction(String villeDepart, String villeArrivee);
  
    Reservation  createPaiementReservation(ReservationRequest reservationRequest);

    List<ReservationDto> infoReservationUser(HttpServletRequest request);
    }
