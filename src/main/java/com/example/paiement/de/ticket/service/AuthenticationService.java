package com.example.paiement.de.ticket.service;


import com.example.paiement.de.ticket.dto.LoginUserDto;

import com.example.paiement.de.ticket.dto.request.UserRequest;
import com.example.paiement.de.ticket.entity.Roles;
import com.example.paiement.de.ticket.entity.Users;
import com.example.paiement.de.ticket.repository.RoleRepository;
import com.example.paiement.de.ticket.repository.UserRepository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import jakarta.servlet.http.HttpServletRequest;


@Service
public class AuthenticationService {
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private final AuthenticationManager authenticationManager;
    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private JwtService jwtService;




    public AuthenticationService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        // this.roleRepository = roleRepository;
    }



public Users signupClient(UserRequest userRequest) {
    // Vérification si le nom d'utilisateur existe déjà
    if (userRepository.findByUsername(userRequest.getUsername()).isPresent()) {
        throw new RuntimeException("Erreur : Cet utilisateur existe déjà !");
    }

    // Vérification de la taille du mot de passe
    String password = userRequest.getPassword();
    if (password.length() < 6 || password.length() > 10) {
        throw new IllegalArgumentException("Le mot de passe doit être entre 6 et 10 caractères");
    }

  
    String username = userRequest.getUsername();
    if (username.isBlank() || username.length() != 10) {
        throw new RuntimeException("Le nom d'utilisateur ne peut pas être vide et doit contenir exactement 10 caractères.");
    }

    // Création d'un nouvel utilisateur
    Users user = new Users();

    try {
        user.setFirstname(userRequest.getFirstname());
        user.setLastname(userRequest.getLastname());
        user.setUsername(userRequest.getUsername());
        user.setTelephone(userRequest.getTelephone());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
    //    user.setActif(userRequest.getActif());

      
     Roles role = roleRepository.findById(2L)
     .orElseThrow(() -> new RuntimeException("Statut non trouvé pour l'ID 1"));
     user.setRole(role);


    } catch (Exception e) {
        e.printStackTrace(); // Affiche la trace de la pile de manière lisible
        throw new RuntimeException("Une erreur est survenue lors de la création de l'utilisateur");
    }

    return userRepository.save(user);
}


public Users signupAdmin(UserRequest userRequest) {
    // Vérification si le nom d'utilisateur existe déjà
    if (userRepository.findByUsername(userRequest.getUsername()).isPresent()) {
        throw new RuntimeException("Erreur : Cet utilisateur existe déjà !");
    }

    // Vérification de la taille du mot de passe
    String password = userRequest.getPassword();
    if (password.length() < 6 || password.length() > 10) {
        throw new IllegalArgumentException("Le mot de passe doit être entre 6 et 10 caractères");
    }
    String username = userRequest.getUsername();
    if (username.isBlank() || username.length() != 10) {
        throw new RuntimeException("Le nom d'utilisateur ne peut pas être vide et doit contenir exactement 10 caractères.");
    }

    // Création d'un nouvel utilisateur
    Users user = new Users();

    try {
        user.setFirstname(userRequest.getFirstname());
        user.setLastname(userRequest.getLastname());
        user.setUsername(userRequest.getUsername());
        user.setTelephone(userRequest.getTelephone());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
    //    user.setActif(userRequest.getActif());

   // Assigner directement l'ID du statut à 1
   Roles role = roleRepository.findById(1L)
       
   .orElseThrow(() -> new RuntimeException("Statut non trouvé pour l'ID 1"));
   user.setRole(role);

    } catch (Exception e) {
        e.printStackTrace(); // Affiche la trace de la pile de manière lisible
        throw new RuntimeException("Une erreur est survenue lors de la création de l'utilisateur");
    }

    return userRepository.save(user);
}

public Users signupGestionnaire(UserRequest userRequest) {
    // Vérification si le nom d'utilisateur existe déjà
    if (userRepository.findByUsername(userRequest.getUsername()).isPresent()) {
        throw new RuntimeException("Erreur : Cet utilisateur existe déjà !");
    }
  // Vérification de la taille du mot de passe
    String password = userRequest.getPassword();
    if (password.length() < 6 || password.length() > 10) {
        throw new IllegalArgumentException("Le mot de passe doit être entre 6 et 10 caractères");
    }
    String username = userRequest.getUsername();
    if (username.isBlank() || username.length() != 10) {
        throw new RuntimeException("Le nom d'utilisateur ne peut pas être vide et doit contenir exactement 10 caractères.");
    }

    // Création d'un nouvel utilisateur
    Users user = new Users();

    try {
        user.setFirstname(userRequest.getFirstname());
        user.setLastname(userRequest.getLastname());
        user.setUsername(userRequest.getUsername());
        user.setTelephone(userRequest.getTelephone());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
     // user.setActif(userRequest.getActif());

    // Assigner directement l'ID du statut à 3
        Roles role = roleRepository.findById(3L)
       
     .orElseThrow(() -> new RuntimeException("Statut non trouvé pour l'ID 1"));
     user.setRole(role);
    

    } catch (Exception e) {
        e.printStackTrace(); // Affiche la trace de la pile de manière lisible
        throw new RuntimeException("Une erreur est survenue lors de la création de l'utilisateur");
    }

    return userRepository.save(user);
}

    public Users updateUser(String currentUsername, String newUsername, String newPassword) {
        // Récupérer l'utilisateur par son username actuel
        Users users = userRepository.findByUsername(currentUsername)
                .orElseThrow(() -> new RuntimeException("L'utilisateur avec l'identifiant " + currentUsername + " n'existe pas"));
    
        // Mise à jour du username si un nouveau est fourni
        if (newUsername != null && !newUsername.isEmpty()) {
            users.setUsername(newUsername);
        }
    
        // Mise à jour du mot de passe si un nouveau est fourni
        if (newPassword != null && !newPassword.isEmpty()) {
            users.setPassword(passwordEncoder.encode(newPassword));
        }
    
        // Enregistrer les modifications dans la base de données
        return userRepository.save(users);
    }
    

    // public Users authenticate(LoginUserDto loginUserDto) {
    //     authenticationManager.authenticate(
    //             new UsernamePasswordAuthenticationToken(
    //                     loginUserDto.getUsername(),
    //                     loginUserDto.getPassword()
    //             )
    //     );
    //     return userRepository.findByUsername(loginUserDto.getUsername()).orElseThrow();

    // }

    public Users authenticate(LoginUserDto loginUserDto) {
        // Validation initiale
        if (loginUserDto == null || loginUserDto.getUsername().isBlank() || loginUserDto.getPassword().isBlank()) {
            throw new IllegalArgumentException("Nom d'utilisateur ou mot de passe manquant.");
        }
    
        // Rechercher l'utilisateur par nom d'utilisateur
        Users user = userRepository.findByUsername(loginUserDto.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé."));
    
        // Vérifier si l'utilisateur est actif
        if (user.getActif()!=true) {
          user.setActif(true);
        }

        userRepository.save(user); 
    
        // Authentifier les credentials
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginUserDto.getUsername(),
                        loginUserDto.getPassword()
                )
        );
    
        return user;
    }


}
