package com.example.paiement.de.ticket.controller;


import com.example.paiement.de.ticket.dto.Destinationdto;

import com.example.paiement.de.ticket.service.DestinationService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/v1/destination") 
public class DestinationController {
    @Autowired
    private DestinationService DestinationService;

    
        @GetMapping("/findAll")
    public ResponseEntity<List<Destinationdto>> findAll(){
        return ResponseEntity.ok(
            DestinationService.findAll().stream().map(Destinationdto::fromEntity).toList()
        );
    }

}
