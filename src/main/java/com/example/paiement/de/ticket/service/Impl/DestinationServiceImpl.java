package com.example.paiement.de.ticket.service.Impl;

import java.util.List;
import com.example.paiement.de.ticket.repository.DestinationRepository;
import com.example.paiement.de.ticket.service.DestinationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.paiement.de.ticket.entity.Destination;


@Service

public class DestinationServiceImpl implements DestinationService{
 @Autowired
    private DestinationRepository DestinationRepository;

    
    @Override
    public List<Destination> findAll() {
        return DestinationRepository.findAll();
    }
}
