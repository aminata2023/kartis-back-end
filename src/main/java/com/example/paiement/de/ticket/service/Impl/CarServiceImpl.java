package com.example.paiement.de.ticket.service.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.paiement.de.ticket.dto.CarDto;


import com.example.paiement.de.ticket.dto.request.CarRequest;

import com.example.paiement.de.ticket.entity.Car;

import com.example.paiement.de.ticket.entity.Gare;
import com.example.paiement.de.ticket.entity.Users;
import com.example.paiement.de.ticket.repository.CarRepository;

import com.example.paiement.de.ticket.repository.UserRepository;
import com.example.paiement.de.ticket.repository.gareRepository;
import com.example.paiement.de.ticket.service.CarService;
import com.example.paiement.de.ticket.service.JwtService;
import jakarta.servlet.http.HttpServletRequest;

@Service

public class CarServiceImpl implements CarService {

    //    @Autowired
    // private CompagnieRepository compagnieRepository;

    @Autowired
    private gareRepository gareRepository;

    @Autowired
    private CarRepository carRepository;

      @Autowired
    private UserRepository userRepository;
    @Autowired
    private JwtService jwtService;


   
public Car createCar(CarRequest carRequest, HttpServletRequest request) {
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

    // Vérifier si l'utilisateur a un rôle avec un ID égal à 1 (Administrateur)
    if (user.getRole() == null || user.getRole().getId_role() != 1) {
        throw new RuntimeException("Pour inscrire une gare, il faut être un Administrateur");
    }

    long id_user = user.getId_user();

    // Trouver la gare associée à l'utilisateur
    Gare gare = gareRepository.findByIdUser(id_user)
            .orElseThrow(() -> new RuntimeException("Gare non trouvée pour l'ID fourni"));

    // Création de la voiture
    Car car = new Car();
    car.setUser(user);
    car.setGare(gare);
    car.setImma_car(carRequest.getImma_car());
    car.setNbre_place(carRequest.getNbre_place());
    car.setNom_chauffeur(carRequest.getNom_chauffeur());
    car.setNum_car(carRequest.getNum_car());
   
    // Générer la liste des sièges disponibles
    List<String> siegesDisponibles = new ArrayList<>();
    for (int i = 1; i <= carRequest.getNbre_place(); i++) {
        siegesDisponibles.add(String.valueOf(i)); // Convertir les numéros en chaîne de caractères
    }

    car.setSiegesDisponibles(siegesDisponibles); // Assigner la liste des sièges disponibles

    // Enregistrement de la voiture
    return carRepository.save(car);
}


//afficher la liste de tous les cars en lien avec l'app 
 @Override
public List<CarDto> findAll() {
    // Récupérer toutes les entités Gare
    List<Car> car = carRepository.findAll();

    // Convertir chaque Gare en GareDto
    List<CarDto> carDtos = car.stream()
            .map(CarDto::fromEntityCar)
            .collect(Collectors.toList());

    return carDtos;
}

//afficher des cars d'une gare 
@Override
public List<CarDto> AfficherCar(HttpServletRequest request) {
 
    //recupérer l'id du gestionnaire du token 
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
    
        Users user = userOptional.get();
        long userId = user.getId_user();
        long idRole = user.getRole().getId_role();
        // Log l'ID de l'utilisateur
   
    //      // Log l'ID de la gare
    // logger.info("ID de la gare: {}", idRole);
        if(idRole == 2){
            throw new IllegalArgumentException("Vous devez etre un admin ou un gestionnaire pour voir la liste des car");  
        }

      // Trouver la gare où se trouve le gestionnaire par son nom d'utilisateur
        Optional<Gare> gareOptional = gareRepository.findByIdUser(userId);
        if (!gareOptional.isPresent()) {
            throw new RuntimeException("gare non trouvé pour le nom d'utilisateur fourni");
        }
    
        Gare gare = gareOptional.get();
        long gareId = gare.getId_gare();
      
        
    // Récupérer toutes les entités Gare
    List<Car> car = carRepository.findByIdGare(gareId);

    // Convertir chaque Gare en GareDto
    List<CarDto> carDtos = car.stream()
            .map(CarDto::fromEntityCar)
            .collect(Collectors.toList());

    return carDtos;
}


}
