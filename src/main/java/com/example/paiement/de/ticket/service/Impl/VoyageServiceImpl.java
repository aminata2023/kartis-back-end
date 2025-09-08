package com.example.paiement.de.ticket.service.Impl;


import com.example.paiement.de.ticket.dto.VoyageDto;

import com.example.paiement.de.ticket.dto.request.VoyageRequest;
import com.example.paiement.de.ticket.entity.Car;
import com.example.paiement.de.ticket.entity.Destination;

import com.example.paiement.de.ticket.entity.Gare;

import com.example.paiement.de.ticket.entity.Users;


import com.example.paiement.de.ticket.entity.Voyage;
import com.example.paiement.de.ticket.repository.CarRepository;
import com.example.paiement.de.ticket.repository.DestinationRepository;

import com.example.paiement.de.ticket.repository.UserRepository;
import com.example.paiement.de.ticket.repository.VoyageRepository;
import com.example.paiement.de.ticket.repository.gareRepository;
import com.example.paiement.de.ticket.service.JwtService;
import com.example.paiement.de.ticket.service.VoyageService;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Sort;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.time.LocalDate;

import java.util.List;
import java.util.Optional;

import java.sql.Date;

import java.util.UUID;
import java.util.stream.Collectors;

@Service

public class VoyageServiceImpl implements VoyageService {

    @Autowired
    private VoyageRepository voyageRepository;


    @Autowired
    private UserRepository userRepository;


    @Autowired
    private DestinationRepository destinationRepository;

    @Autowired
    private gareRepository gareRepository;
    @Autowired
    private CarRepository carRepository;
    @Autowired
    private JwtService jwtService;
    
    
    


  

    @Override
    public Voyage create(VoyageRequest voyageRequest, HttpServletRequest request) {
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
    
      
        long id_user = user.getId_user();
    
        Gare gare = gareRepository.findByIdUser(id_user)
                .orElseThrow(() -> new RuntimeException("Gare non trouvée pour l'utilisateur fourni."));
    
       
       Car car = null;
  
   

        Optional<Destination> destinationOptional = destinationRepository.findById(voyageRequest.getDestination_id());
        if (!destinationOptional.isPresent()) {
            throw new RuntimeException("Destination non trouvée pour le nom d'utilisateur fourni.");
        }
    
        // Vérifier si l'utilisateur existe
        Destination destination = destinationOptional.get();
    
        // Générer un numéro de voyage unique
        String numeroVoyage = generateUniqueVoyageNumber();
    
        // Créer le voyage
        Voyage voyage = new Voyage();
        voyage.setUsers(user);
    
        voyage.setCar(car);  // Car est initialisé à null
        voyage.setGare(gare);
        voyage.setNumeroVoyage(numeroVoyage);
        voyage.setTarif(voyageRequest.getTarif());
       
        voyage.setDateDepart(voyageRequest.getDateDepart());
        voyage.setHeure_depart(voyageRequest.getHeure_depart()); // Utiliser LocalTime
        voyage.setDestination(destination);
    
        return voyageRepository.save(voyage);
    }
    
    
    @Override
    public void AssignerCar(HttpServletRequest request) {
    
        // Récupérer l'en-tête d'autorisation
        String authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            throw new IllegalArgumentException("Aucun token JWT fourni ou format invalide.");
        }
    
        // Extraire le token JWT
        String token = authorizationHeader.substring(7); // Supprimer "Bearer "
        String username = jwtService.extractUsername(token);
    
        // Trouver l'utilisateur par son nom d'utilisateur
        Users user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé pour le nom d'utilisateur fourni."));
    
        long userId = user.getId_user();
        Optional<Gare> gareOptional = gareRepository.findByIdUser(userId);
        Gare gare = gareOptional.orElseThrow(() -> new RuntimeException("Gare non trouvée pour cet utilisateur."));
        long gareId = gare.getId_gare();
    
        // Obtenir la liste de tous les voyages pour cette gare
        List<Voyage> voyages = voyageRepository.findByGareId(gareId);
        List<Car> cars = carRepository.findByGareId(gareId, Sort.by(Sort.Order.asc("id")));
    
        int carIndex = 0;
    
        // Itérer sur chaque voyage et assigner une voiture si disponible
        for (Voyage voyage : voyages) {
            if (voyage.getCar() == null) {
                // Chercher une voiture non attribuée
                while (carIndex < cars.size()) {
                    Car car = cars.get(carIndex);
                    boolean carAlreadyAssigned = voyageRepository.existsByCarId(car.getId_car());
    
                    if (!carAlreadyAssigned) {
                        voyage.setCar(car);
                        voyageRepository.save(voyage);
                        carIndex++;
                        break; // Sortir de la boucle while pour passer au voyage suivant
                    } else {
                        carIndex++;
                    }
                }
            }
        }
    
        // Vérification finale et log des résultats
        long voyagesSansCars = voyages.stream().filter(v -> v.getCar() == null).count();
        if (voyagesSansCars > 0) {
            System.out.println("Impossible tous les cars disponibles ont été déjà assignés: cars indisponibles");
        } else {
            System.out.println("Tous les voyages ont été assignés à des cars.");
        }
    }
    
    
    public long getVoyagesSansCarsCount() {
        return voyageRepository.findAll()
                .stream()
                .filter(v -> v.getCar() == null)
                .count();
    }
    
    private String generateUniqueVoyageNumber() {
        String uuid = UUID.randomUUID().toString().replace("-", ""); // Remove dashes
        return "V" + uuid.substring(0, 5).toUpperCase(); // Take first 5 characters and convert to uppercase
    }

     public String remove(String numeroVoyage) {
        Voyage voyage = voyageRepository.findByNumeroVoyage(numeroVoyage);
        if (voyage != null) {
            voyageRepository.delete(voyage);
            return "Le voyage avec le numéro " + numeroVoyage + " a été supprimé avec succès.";
        } else {
            return "Voyage non trouvé pour le numéro fourni.";
        }
    }
    // @Override
    // public Voyage findByNumeroVoyage(String numeroVoyage) {
    //     return voyageRepository.findByNumeroVoyage(numeroVoyage);
    // }

    
@Override
public List<VoyageDto> findAll(HttpServletRequest request) {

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

     long id_user = user.getId_user();
    // Récupérer toutes les entités Gare
    List<Voyage> voyages = voyageRepository.findByIdUser(id_user);

    // Convertir chaque Gare en GareDto
    List<VoyageDto> voyageDtos = voyages.stream()
            .map(VoyageDto::fromEntity)
            .collect(Collectors.toList());

    return voyageDtos;
}
@Override
public ResponseEntity<?> changerStatut(String numeroVoyage, Long statutId) {
    try {
        // Trouver le voyage par son numéro
        Voyage voyage = voyageRepository.findByNumeroVoyage(numeroVoyage);
        
        if (voyage == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Voyage non trouvé pour le numéro fourni.");
        }
        
        // Trouver le nouveau statut par son ID
    
    
        // Sauvegarder les modifications
        voyageRepository.save(voyage);
        
        return ResponseEntity.ok("Statut du voyage changé");
    } catch (RuntimeException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
    }
}


@Override
public List<VoyageDto> AfficherPourPayerTicket(String villeDepart, String villeArrivee, Date dateDepart) {
    // Obtenir la date actuelle
    Date today = new Date(System.currentTimeMillis());

    // Vérifier si la date de départ est antérieure à la date actuelle
    if (dateDepart.before(today)) {
        return List.of(); //retourner un message d'erreur
    }

    List<Voyage> voyages = voyageRepository.TrouverReservation(villeDepart, villeArrivee, dateDepart);

    // Convertir chaque Voyage en VoyageDto
    List<VoyageDto> voyageDtos = voyages.stream()
            .map(VoyageDto::fromEntity)
            .collect(Collectors.toList());

    return voyageDtos;
}


    @Override
    public List<VoyageDto> AfficherVoyageJour() {
        // Obtenir la date actuelle
        LocalDate today = LocalDate.now();
        Date sqlToday = Date.valueOf(today);  // Convertir LocalDate en java.sql.Date
    
        // Récupérer les voyages pour la date actuelle
        List<Voyage> voyages = voyageRepository.findByDateDepart(sqlToday);
    
        // Convertir les entités Voyage en VoyageDto
        List<VoyageDto> voyageDtos = voyages.stream()
                .map(VoyageDto::fromEntity)
                .collect(Collectors.toList());
    
        return voyageDtos;

}




}

    
