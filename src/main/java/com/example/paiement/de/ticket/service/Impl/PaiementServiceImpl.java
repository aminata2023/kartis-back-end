package com.example.paiement.de.ticket.service.Impl;

import com.example.paiement.de.ticket.dto.InfoPaiementDTO;
import com.example.paiement.de.ticket.dto.PaiementDto;

import com.example.paiement.de.ticket.dto.request.PaiementRequest;

import com.example.paiement.de.ticket.entity.Paiement;

import com.example.paiement.de.ticket.entity.StatutPaiement;
import com.example.paiement.de.ticket.entity.StatutPaiementEnum;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.paiement.de.ticket.entity.Users;
import com.example.paiement.de.ticket.entity.Voyage;
import com.example.paiement.de.ticket.repository.PaiementRepository;
import com.example.paiement.de.ticket.repository.ReservationRepository;
import com.example.paiement.de.ticket.repository.StatutPaiementRepository;
import com.example.paiement.de.ticket.repository.UserRepository;
import com.example.paiement.de.ticket.repository.VoyageRepository;
import com.example.paiement.de.ticket.service.*;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import java.util.UUID;
import java.util.stream.Collectors;

@Service

public class PaiementServiceImpl implements PaiementService {

    @Autowired
    private PaiementRepository paiementRepository;


//    @Autowired
//    private VilleService villeService;

 
    // @Autowired
    // private ReservationService reservationService;

    // @Autowired
    // private ReservationRepository reservationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VoyageRepository voyageRepository;

    @Autowired
    private StatutPaiementRepository statutPaiementRepository;



    @Autowired
    private JwtService jwtService;


    @Value("src/main/resources/static/pdf")
    private String BaseDir;
    public String generateNumeroPiaement(){
        UUID uuid = UUID.randomUUID();
        return uuid.toString().replaceAll("-", "");
    }

  

    public PaiementServiceImpl (PaiementRepository paiementRepository, ReservationRepository reservationRepository) {
        this.paiementRepository = paiementRepository;
        
    }

    @Override
    public List<Paiement> findAll() {

        return paiementRepository.findAll();
    }


    @Override
public PaiementDto createPaiementVoyage(PaiementRequest paiementRequest, HttpServletRequest request) {
    // Initialiser le logger
    Logger logger = LoggerFactory.getLogger(getClass());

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

    // Loguer l'ID de l'utilisateur retrouvé
    logger.info("Utilisateur retrouvé avec ID : {}", user.getId_user());

    // Vérifier si l'utilisateur a un rôle avec un ID égal à 2 (Client)
    if (user.getRole() == null || user.getRole().getId_role() != 2) {
        throw new RuntimeException("Il faut être un client pour effectuer un paiement.");
    }

    // Assigner directement l'ID du statut à 1
    StatutPaiement statut = statutPaiementRepository.findById(2L)
            .orElseThrow(() -> new RuntimeException("Statut non trouvé pour l'ID 1"));

    // Récupérer le voyage par son numéro de voyage
    Optional<Voyage> voyageOptional = Optional.of(voyageRepository.findByNumeroVoyage(paiementRequest.getNumero_voyage()));

    Voyage voyage = voyageOptional.get();

    // Loguer le numéro du voyage retrouvé
    logger.info("Voyage retrouvé avec numéro : {}", voyage.getNumeroVoyage());

    // Vérifier si l'heure de départ du voyage est inférieure à l'heure actuelle
    LocalTime heureVoyage = voyage.getHeure_depart();
    LocalTime heureActuelle = LocalTime.now();

    if (heureVoyage.isBefore(heureActuelle)) {
        throw new RuntimeException("L'heure de départ du voyage est passée.");
    }



    // Générer un numéro de paiement unique
    String numeroPaiement = generateNumeroPiaement();
    Long nbre_place = paiementRequest.getNbre_place();
    if (nbre_place <= 0) {
        throw new RuntimeException("Le nombre de ticket à acheter ne peut être nul");
    }
    if (nbre_place > voyage.getCar().getNbre_place()) {
        throw new RuntimeException("Paiement impossible, plus de places disponibles.");
    }

    Long montant_a_payer = voyage.getTarif() * nbre_place;

    // Récupérer les sièges disponibles
    List<String> siegesDisponibles = voyage.getCar().getSiegesDisponibles();

    // Vérifier s'il y a suffisamment de sièges disponibles
    if (siegesDisponibles.size() < nbre_place) {
        throw new RuntimeException("Pas assez de sièges disponibles.");
    }

    // Sélectionner les sièges pour cet utilisateur
    List<String> siegesOccupes = siegesDisponibles.subList(0, Math.toIntExact(nbre_place));

    // Mettre à jour la liste des sièges disponibles en retirant ceux qui ont été attribués
    List<String> siegesRestants = new ArrayList<>(siegesDisponibles);
    siegesRestants.removeAll(siegesOccupes);

    voyage.getCar().setSiegesDisponibles(siegesRestants);

    //retirer l'argent de son compte

    // Créer le paiement
    Paiement paiement = new Paiement();
    paiement.setScann(false);
    paiement.setUser(user);
    paiement.setStatutpaiement(statut);
    paiement.setNumero(numeroPaiement);
    paiement.setMontant(montant_a_payer);
    paiement.setNbre_place(nbre_place);
    paiement.setVoyage(voyage);

    // Sauvegarder le paiement
    Paiement savedPaiement = paiementRepository.save(paiement);

    // Retourner le DTO à partir de l'entité sauvegardée avec les sièges occupés
    return PaiementDto.fromEntityPaiement(savedPaiement, siegesOccupes);
}


// @Override
// public PaiementDto createPaiementVoyage(PaiementRequest paiementRequest, HttpServletRequest request) {
//     // Récupérer l'en-tête d'autorisation pour le token JWT
//     String authorizationHeader = request.getHeader("Authorization");
//     if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
//         throw new IllegalArgumentException("Aucun token JWT fourni ou format invalide.");
//     }

//     // Extraire le token JWT
//     String token = authorizationHeader.substring(7); // Supprimer "Bearer "
//     String username = jwtService.extractUsername(token);

//     // Trouver l'utilisateur par son nom d'utilisateur
//     Optional<Users> userOptional = userRepository.findByUsername(username);
//     if (!userOptional.isPresent()) {
//         throw new RuntimeException("Utilisateur non trouvé pour le nom d'utilisateur fourni.");
//     }

//     // Vérifier si l'utilisateur existe
//     Users user = userOptional.get();

//     // Loguer l'ID de l'utilisateur retrouvé
//     logger.info("Utilisateur retrouvé avec ID : {}", user.getId_user());

//     // Vérifier si l'utilisateur a un rôle avec un ID égal à 2 (Client)
//     if (user.getRole() == null || user.getRole().getId_role() != 2) {
//         throw new RuntimeException("Il faut être un client pour effectuer un paiement.");
//     }

//     // Récupérer le statut de paiement
//     StatutPaiement statut = statutPaiementRepository.findById(1L)
//             .orElseThrow(() -> new RuntimeException("Statut non correspondant"));

//     // Récupérer le voyage par son numéro de voyage
//     Optional<Voyage> voyageOptional = Optional.of(voyageRepository.findByNumeroVoyage(paiementRequest.getNumero_voyage()));
//     Voyage voyage = voyageOptional.get();

//     // Vérifier si l'heure de départ du voyage est inférieure à l'heure actuelle
//     LocalTime heureVoyage = voyage.getHeure_depart();
//     LocalTime heureActuelle = LocalTime.now();

//     if (heureVoyage.isBefore(heureActuelle)) {
//         throw new RuntimeException("L'heure de départ du voyage est passée.");
//     }

//     // Vérification du nombre de places disponibles
//     Long nbre_place = paiementRequest.getNbre_place();
//     if (nbre_place <= 0) {
//         throw new RuntimeException("Le nombre de tickets à acheter ne peut être nul");
//     }
//     if (nbre_place > voyage.getCar().getNbre_place()) {
//         throw new RuntimeException("Paiement impossible, plus de places disponibles.");
//     }

//     Long montant_a_payer = voyage.getTarif() * nbre_place;
//     // Récupérer les sièges disponibles
//     List<String> siegesDisponibles = voyage.getCar().getSiegesDisponibles();

//     // Vérifier s'il y a suffisamment de sièges disponibles
//     if (siegesDisponibles.size() < nbre_place) {
//         throw new RuntimeException("Pas assez de sièges disponibles.");
//     }

//     // Sélectionner les sièges pour cet utilisateur
//     List<String> siegesOccupes = siegesDisponibles.subList(0, Math.toIntExact(nbre_place));

//     // Mettre à jour la liste des sièges disponibles en retirant ceux qui ont été attribués
//     List<String> siegesRestants = new ArrayList<>(siegesDisponibles);
//     siegesRestants.removeAll(siegesOccupes);

//     voyage.getCar().setSiegesDisponibles(siegesRestants);
    
//     // Préparer la requête pour Bizao
//     JsonObject requestBody = new JsonObject();
//     requestBody.addProperty("amount", montant_a_payer);
//     requestBody.addProperty("currency", "XOF");  // Remplacez par la devise appropriée
//     requestBody.addProperty("phone_number", user.getTelephone());
//     requestBody.addProperty("order_id", generateNumeroPiaement());  // Remplacez par un ID unique

//     // Convertir l'objet JSON en String
//     String jsonString = requestBody.toString();

//     // Récupérer la clé d'accès pour l'API Bizao
//     String accessKey = "4qa1bae4-3f9b-346-9t8b-c0e4d4ef"; 

//     // Envoyer la requête à Bizao
//     String transactionId = null;
//     String paymentStatus = null;

//     try {
//         // URL de l'API Bizao (préproduction ou production)
//         URL url = new URL("https://preproduction-gateway.bizao.com/debitCard/v2");
//         HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//         connection.setRequestMethod("POST");
//         connection.setRequestProperty("Content-Type", "application/json");
//         connection.setRequestProperty("Authorization", "Bearer " + accessKey); // Ajouter la clé d'accès ici
//         connection.setDoOutput(true);

//         // Envoyer le JSON dans le corps de la requête
//         try (OutputStream os = (OutputStream) connection.getOutputStream()) {
//             byte[] input = jsonString.getBytes("utf-8");
//             os.write(input, 0, input.length);
//         }

//         // Lire la réponse de l'API Bizao
//         BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//         String inputLine;
//         StringBuffer response = new StringBuffer();
//         while ((inputLine = in.readLine()) != null) {
//             response.append(inputLine);
//         }
//         in.close();

//         // Analyser la réponse JSON
//         JsonObject responseJson = JsonParser.parseString(response.toString()).getAsJsonObject();
//         transactionId = responseJson.get("transaction_id").getAsString();
//         paymentStatus = responseJson.get("status").getAsString();

//         // Loguer la transaction
//         logger.info("Transaction ID : {}", transactionId);
//         logger.info("Statut du paiement : {}", paymentStatus);

//     } catch (Exception e) {
//         e.printStackTrace();
//         throw new RuntimeException("Erreur lors de l'appel à l'API Bizao.");
//     }

//     // Vérifier le statut de paiement
//     if ("success".equalsIgnoreCase(paymentStatus)) {
//         // Créer le paiement si le statut est "success"
//         Paiement paiement = new Paiement();
//         paiement.setScann(false);
//         paiement.setUser(user);
//         paiement.setStatutpaiement(statut);
//         paiement.setNumero(transactionId); // Utiliser l'ID de la transaction Bizao
//         paiement.setMontant(montant_a_payer);
//         paiement.setNbre_place(nbre_place);
//         paiement.setVoyage(voyage);

//         // Sauvegarder le paiement
//         Paiement savedPaiement = paiementRepository.save(paiement);
//         return PaiementDto.fromEntityPaiement(savedPaiement, siegesOccupes);
//     } else {
//         throw new RuntimeException("Le paiement a échoué, statut: " + paymentStatus);
//     }
// }

@Override
public List<InfoPaiementDTO> infoPaiementUser(HttpServletRequest request) {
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

       // Vérifier si l'utilisateur a un rôle avec un ID égal à 2 (Client)
if (user.getRole() == null || user.getRole().getId_role() != 2) {
    throw new RuntimeException("Il faut être un client pour voir son historique.");
}
    // Trouver la liste des paiements associés à l'utilisateur
    List<Paiement> paiements = paiementRepository.findByIdUser(userId);
    // Transformer chaque Paiement en PaiementDto
    return paiements.stream()
            .map(InfoPaiementDTO::fromEntityPaiement)
            .collect(Collectors.toList());
}

    
    @Override
    public Boolean ScannBillet(String numeropaiement, HttpServletRequest request) {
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
            .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé pour le nom d'utilisateur fourni"));
    
        // Vérifier si l'utilisateur a un rôle avec un ID égal à 1 (Admin)
        if (user.getRole() == null || user.getRole().getId_role() != 1) {
            throw new RuntimeException("Il faut être un Administrateur pour pouvoir scanner.");
        }
    
        // Recherche du paiement par ID
        Paiement billet = paiementRepository.findByNumero(numeropaiement)
            .orElseThrow(() -> new RuntimeException("Billet non trouvé"));
    
        // Vérification du statut du paiement
        if (StatutPaiementEnum.SUCCESS.equals(billet.getStatutpaiement().getLibelle())) {
            if (!billet.getScann()) {
                // Si le billet n'a pas encore été scanné, on le marque comme scanné
                billet.setScann(true);
                paiementRepository.save(billet);
                return true; // Retourne true si le billet a été scanné avec succès
            } else {
                throw new RuntimeException("Billet déjà scanné.");
            }
        } else {
            throw new RuntimeException("Ticket non valide!");
        }
    }
    


}

