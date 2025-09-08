package com.example.paiement.de.ticket.service.Impl;

import com.example.paiement.de.ticket.dto.request.ReservationRequest;

import com.example.paiement.de.ticket.entity.*;

import com.example.paiement.de.ticket.repository.PaiementRepository;
import com.example.paiement.de.ticket.repository.ReservationRepository;
import com.example.paiement.de.ticket.repository.StatutPaiementRepository;
import com.example.paiement.de.ticket.repository.StatutReservationRepository;
import com.example.paiement.de.ticket.repository.UserRepository;
import com.example.paiement.de.ticket.repository.VoyageRepository;
import com.example.paiement.de.ticket.service.*;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.paiement.de.ticket.dto.ReservationDto;


import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service

public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private JwtService jwtService;



 @Autowired
 VoyageRepository voyageRepository;

 
 @Autowired
 StatutPaiementRepository statutPaiementRepository;

 
 @Autowired
 PaiementRepository paiementRepository;
 @Autowired
 StatutReservationRepository statutReservationRepository;

    @Autowired
    private UserRepository userRepository;

 

    public ReservationServiceImpl(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
//        this.compagnieVilleRepository = compagnieVilleRepository;
    }

//     @Override
//     public Reservation create(ReservationRequest reservationRequest) {
//         Users users = userService.getCurrentUserUsers();

//         if (users.getId()==null){
//             users = userRepository.save(users);
//         }

//        /* UserRequest userRequest = new UserRequest();
//         userRequest.setFirstname(reservationRequest.getFirstname());
//         userRequest.setLastname(reservationRequest.getLastname());
//         userRequest.setUsername(reservationRequest.getUsername());
//         userRequest.setPassword(reservationRequest.getPassword());
//         Users users = userService.createUser(userRequest);
// */
//         Ville villeDepart = villeService.findByNomVille(reservationRequest.getVilleDepart());
//         Ville villeArrivee = villeService.findByNomVille(reservationRequest.getVilleArrivee());

//         if (villeDepart == null || villeArrivee == null || villeDepart.equals(villeArrivee)) {
//             throw new VilleNotFoundException();
//         }

//         // Récupérer les compagnies associées aux villes de départ et d'arrivée
//         List<CompagnieVille> compagniesVilleDepart = compagnieVilleRepository.findByVille(villeDepart);
//         List<CompagnieVille> compagniesVilleArrivee = compagnieVilleRepository.findByVille(villeArrivee);

//         if (compagniesVilleDepart.isEmpty() || compagniesVilleArrivee.isEmpty()) {
//             throw new CompagnieVilleNotFoundException();
//         }

//         // Vérifier que les compagnies associées aux villes de départ et d'arrivée sont les mêmes
//         Compagnie compagnieDepart = compagniesVilleDepart.get(0).getCompagnie();
//         Compagnie compagnieArrivee = compagniesVilleArrivee.get(0).getCompagnie();

//         if (!compagnieDepart.equals(compagnieArrivee)) {
//             throw new CompagnieVilleNotFoundException();
//         }

//         // Créer la réservation uniquement si la compagnie de départ est égale à la compagnie d'arrivée
//         Reservation reservation = Reservation.builder()
//                 .codeReservation(generateCodeReservation())
//                 .nombreReservation(reservationRequest.getNombreReservation())
//                 .dateDepart(reservationRequest.getDateDepart())
//                 .compagnie(compagnieDepart)
//                 .villeDepart(villeDepart)
//                 .villeArrivee(villeArrivee)
//                 .build();

//         // Enregistrer la réservation dans la base de données
//         reservation = reservationRepository.save(reservation);
//         return reservation;
//     }

      /*  @Override
        public Reservation create(ReservationRequest reservationRequest) {
            Ville villeDepart = villeService.findByNomVille(reservationRequest.getVilleDepart());
            Ville villeArrivee = villeService.findByNomVille(reservationRequest.getVilleArrivee());

            if (villeDepart == null || villeArrivee == null || villeDepart.equals(villeArrivee)) {
                throw new VilleNotFoundException();
            }

            // Récupérer les compagnies associées aux villes de départ et d'arrivée
            List<CompagnieVille> compagniesVilleDepart = compagnieVilleRepository.findByVille(villeDepart);
            List<CompagnieVille> compagniesVilleArrivee = compagnieVilleRepository.findByVille(villeArrivee);

            if (compagniesVilleDepart.isEmpty() || compagniesVilleArrivee.isEmpty()) {
                throw new CompagnieVilleNotFoundException();
            }

            // Vérifier que les compagnies associées aux villes de départ et d'arrivée sont les mêmes
            Compagnie compagnieDepart = compagniesVilleDepart.get(0).getCompagnie();
            Compagnie compagnieArrivee = compagniesVilleArrivee.get(0).getCompagnie();

            if (compagnieDepart.equals(compagnieArrivee)) {
                Reservation reservation = Reservation.builder()
                        .codeReservation(generateCodeReservation())
                        .nombreReservation(reservationRequest.getNombreReservation())
                        .dateDepart(reservationRequest.getDateDepart())
                        .compagnie(compagnieDepart)
                        .villeDepart(villeDepart)
                        .villeArrivee(villeArrivee)
                        .build();

                // Enregistrer la réservation dans la base de données
                return reservationRepository.save(reservation);

            }else {
                throw new CompagnieVilleNotFoundException();
            }
        }*/



//    .villeDepart(compagnieVilleService.findByVille(reservationRequest.getVilleDepart()))
//    public List<Ville> getVillesByCompagnie(String nomCompagnie) {
//        List<CompagnieVille> compagnieVilles = compagnieVilleRepository.findByCompagnieNom(nomCompagnie);
//        return compagnieVilles.stream()
//                .map(CompagnieVille::getVille)
//                .collect(Collectors.toList());
//    }

//    @Override
//    public Reservation saveVille(Ville nomVille, Long id) {
//        Reservation reservation = reservationRepository.findById(id).orElse(null);
////        if (reservation != null) {
////            reservation.setVille(ville);
////            reservation = reservationRepository.save(reservation);
////        } else {
////            throw new RuntimeException("La réservation avec l'ID " + id + " n'existe pas.");
////        }
//       // reservation.setVille(nomVille);
//        reservation = reservationRepository.save(reservation);
//        return reservation;
//    }


    // @Override
    // public Reservation findByVilleDepartAndVilleArrivee(String villeDepart, String villeArrivee) {
    //     return reservationRepository.findByCodeReservation(villeDepart);
    // }

    // @Override
    // public Reservation verifyTransaction(String villeDepart, String villeArrivee) {
    //    if (!villeDepart.isEmpty() && villeDepart != villeArrivee){
    //        return findByCodeReservation(villeDepart);

    //    }
    //     return null;
    // }

//    @Override
//    public Transaction findByRedirectUrl(String redirectUrl) {
//        return transactionRepository.findByRedirectUrl(redirectUrl);
//    }


//     @Override
//     public Reservation saveVille(Ville idVille, Long id) {
//        Reservation reservation = reservationRepository.findById(id).orElse(null);
//        //reservation.setVille(idVille);
//        reservation = reservationRepository.save(reservation);
// //        reservation.setVilleArrivee(idVille.getNomVille());
// //        reservation.setVilleDepart(idVille.getNomVille());
//        return reservation;
//     }

//    @Override
//    public Versement saveCanal(Canal codeCanal, Long id) {
//        Versement versement = versementRepository.findById(id).orElse(null);
//        versement.setCanal(codeCanal);
//        versement = versementRepository.save(versement);
//        return versement;




@Override
public List<Reservation> findAll() {
    return reservationRepository.findAll();
}

@Override
public Optional<Reservation> findByCodeReservation(String codeReservation) {
    return reservationRepository.findByCodeReservation(codeReservation);
}

public String generateCodeReservation(){
    UUID uuid = UUID.randomUUID();
    return uuid.toString().replaceAll("-", "");
}

public String generateNumeroPaiement(){
    UUID uuid = UUID.randomUUID();
    return uuid.toString().replaceAll("-", "");
}

@Override
public Reservation createPaiementReservation(ReservationRequest reservationRequest) {
    if (reservationRequest.getId_user() == null) {
        throw new RuntimeException("L'ID du user ne doit pas être nul");
    }

    Users user = userRepository.findById(reservationRequest.getId_user())
            .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé pour l'ID fourni"));

    if (user.getRole() == null || user.getRole().getId_role() != 2) {
        throw new RuntimeException("le paiement est relatif à un client");
    }

    StatutPaiement statut = statutPaiementRepository.findById(1L)
        .orElseThrow(() -> new RuntimeException("Statut non trouvé pour l'ID 2"));
    StatutReservation statut2 = statutReservationRepository.findById(2L)
        .orElseThrow(() -> new RuntimeException("Statut non trouvé pour l'ID 2"));

    Voyage voyage = voyageRepository.findById(reservationRequest.getId_voyage())
            .orElseThrow(() -> new RuntimeException("Voyage non trouvé pour l'ID fourni"));

    if (voyage == null) {
        throw new RuntimeException("Le voyage ne doit pas être nul.");
    }


  // Vérifier si l'heure de départ du voyage est inférieure à l'heure actuelle
  LocalTime heureVoyage = voyage.getHeure_depart();
  LocalTime heureActuelle = LocalTime.now();

  if (heureVoyage.isBefore(heureActuelle)) {
      throw new RuntimeException("L'heure de départ du voyage est passée.");
  }



    String numeroPaiement = generateNumeroPaiement();
    String codeReservation = generateCodeReservation();

    Long nbre_place = reservationRequest.getNombreticket_reservation();
    if (nbre_place > voyage.getCar().getNbre_place()) {
        throw new RuntimeException("Paiement impossible, plus de place disponible");
    }
    Long montant_a_payer = voyage.getTarif() * nbre_place;

    Paiement paiement = new Paiement();
    paiement.setUser(user);
    paiement.setStatutpaiement(statut);
    paiement.setNumero(numeroPaiement);
    paiement.setMontant(montant_a_payer);
    paiement.setNbre_place(nbre_place);
    paiement.setVoyage(voyage);
    paiement = paiementRepository.save(paiement);

    Reservation reservation = new Reservation();
    reservation.setPaiement(paiement);
    reservation.setVoyage(voyage);
    reservation.setUser(user);
    reservation.setCodeReservation(codeReservation);
    reservation.setNombreticket_reservation(nbre_place);
    reservation.setStatutreservation(statut2);

    return reservationRepository.save(reservation);
}

 //Apres avoir sauvegarder retourner les infos du RecuDtoReservation et le Qr Code (scannable une seule fois , valide jusqu'a la date et l'heure de depart) sous format pdf 


 //sinon paiement impossible solde insuffisant (statutPaiement et reservation impossible impossible)


  
    @Override
    public List<ReservationDto> infoReservationUser(HttpServletRequest request) {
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
    
        Users user = userOptional.get();
        long userId = user.getId_user();
    
        // Trouver la liste des paiements associés à l'utilisateur
        List<Reservation> reservations = reservationRepository.findByIdUser(userId);
    
        if (reservations.isEmpty()) {
            throw new RuntimeException("Aucun paiement trouvé pour l'utilisateur avec l'ID fourni");
        }
    
        // Transformer chaque Paiement en PaiementDto
        return reservations.stream()
                .map(ReservationDto::fromEntity)
                .collect(Collectors.toList());
    }
    
}







