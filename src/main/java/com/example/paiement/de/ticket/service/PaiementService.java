package com.example.paiement.de.ticket.service;

import com.example.paiement.de.ticket.dto.InfoPaiementDTO;
import com.example.paiement.de.ticket.dto.PaiementDto;

import com.example.paiement.de.ticket.dto.request.PaiementRequest;

import com.example.paiement.de.ticket.entity.Paiement;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;


public interface PaiementService {
  PaiementDto   createPaiementVoyage(PaiementRequest paiementRequest,HttpServletRequest request);
//  Paiement createPaiementVoyage(PaiementRequest paiementRequest,HttpServletRequest request);
// RecuDtoVoyage createPaiementVoyage(PaiementRequest paiementRequest,HttpServletRequest request);
 List<InfoPaiementDTO> infoPaiementUser(HttpServletRequest request);
     List<Paiement> findAll();

     Boolean ScannBillet(String numeropaiement, HttpServletRequest request);
}
