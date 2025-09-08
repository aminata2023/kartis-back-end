package com.example.paiement.de.ticket.service.Impl;


import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.paiement.de.ticket.dto.GareDto;
import com.example.paiement.de.ticket.dto.request.GareRequest;

import com.example.paiement.de.ticket.entity.Gare;

import jakarta.servlet.http.HttpServletRequest;


@Service
public interface GareService {



  public Gare createGare(GareRequest gareRequest,HttpServletRequest request);

  public Optional<GareDto> findAll(HttpServletRequest request);

}



