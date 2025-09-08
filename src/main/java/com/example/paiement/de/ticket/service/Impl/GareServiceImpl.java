package com.example.paiement.de.ticket.service.Impl;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.paiement.de.ticket.dto.GareDto;
import com.example.paiement.de.ticket.dto.request.GareRequest;
import com.example.paiement.de.ticket.entity.Gare;
import com.example.paiement.de.ticket.entity.Users;
import com.example.paiement.de.ticket.entity.Ville;

import com.example.paiement.de.ticket.repository.UserRepository;
import com.example.paiement.de.ticket.repository.VilleRepository;
import com.example.paiement.de.ticket.repository.gareRepository;
import com.example.paiement.de.ticket.service.JwtService;

import jakarta.servlet.http.HttpServletRequest;


@Service
public class GareServiceImpl implements GareService {

    @Autowired
    private gareRepository gareRepository;

    @Autowired
    private VilleRepository villeRepository;

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtService jwtService;


    public Gare createGare(GareRequest gareRequest,HttpServletRequest request) {

    

        // Récupérer l'en-tête d'autorisation
        String authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Aucun token JWT fourni ou format invalide.");
        }
    
        // Extraire le token JWT
        String token = authorizationHeader.substring(7); // Supprimer "Bearer "
        String username = jwtService.extractUsername(token);
    
        // Trouver l'utilisateur par son nom d'utilisateur
        Optional<Users> userOptional = userRepository.findByUsername(username);
        if (!userOptional.isPresent()) {
            throw new RuntimeException("Utilisateur non trouvé pour le nom d'utilisateur fourni");
        }
      
        // Vérifier si l'utilisateur existe
        Users user = userOptional.get();
       
      
        // Vérifier si l'utilisateur a un rôle avec un ID égal à 3
        if (user.getRole() == null || user.getRole().getId_role() != 1) {
            throw new RuntimeException("Pour inscrire une gare, il faut être un Administrateur");
        }
        // Vérifier si la ville existe
        Ville ville = villeRepository.findById(gareRequest.getVille())
                .orElseThrow(() -> new RuntimeException("Ville non trouvée pour l'ID fourni"));
    
        // Création de la gare
        Gare gare = new Gare();
        gare.setNom_gare(gareRequest.getNomGare());
        gare.setNom_compagnie(gareRequest.getNomCompagnie());
        gare.setVille(ville);
        gare.setUser(user);
    
        // Enregistrement de la gare
        return gareRepository.save(gare);
    }

//Voir les infos sur sa gare

@Override

public Optional<GareDto> findAll(HttpServletRequest request) {

    // Récupérer l'en-tête d'autorisation
    String authorizationHeader = request.getHeader("Authorization");
    if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
        throw new IllegalArgumentException("Aucun token JWT fourni ou format invalide.");
    }

    // Extraire le token JWT
    String token = authorizationHeader.substring(7); // Supprimer "Bearer "
    String username = jwtService.extractUsername(token);

    // Trouver l'utilisateur par son nom d'utilisateur
    Optional<Users> userOptional = userRepository.findByUsername(username);
    if (!userOptional.isPresent()) {
        throw new RuntimeException("Utilisateur non trouvé pour le nom d'utilisateur fourni.");
    }

    // Vérifier si l'utilisateur existe
    Users user = userOptional.get();

    // Vérifier si l'utilisateur a un rôle avec un ID égal à 1 (Administrateur)
    if (user.getRole() == null || user.getRole().getId_role() != 1) {
        throw new RuntimeException("Pour inscrire une gare, il faut être un Administrateur.");
    }

    // Récupérer la gare associée à l'utilisateur
    Optional<Gare> gareOptional = gareRepository.findByIdUser(user.getId_user());

    // Convertir l'Optional<Gare> en Optional<GareDto>
    return gareOptional.map(GareDto::fromEntityGare);
}



}
