package com.example.paiement.de.ticket.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.paiement.de.ticket.entity.Destination;

@Service
public interface DestinationService {
public List<Destination> findAll();
}
