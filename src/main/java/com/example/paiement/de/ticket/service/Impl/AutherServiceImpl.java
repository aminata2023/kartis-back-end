package com.example.paiement.de.ticket.service.Impl;


import com.example.paiement.de.ticket.entity.TypesRoles;
import com.example.paiement.de.ticket.entity.Users;
import com.example.paiement.de.ticket.repository.UserRepository;
import com.example.paiement.de.ticket.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.paiement.de.ticket.dto.UserDTO;
import com.example.paiement.de.ticket.dto.request.UserRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AutherServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Override
    public Users createUser(UserRequest userRequest) {
        // if (userRequest.getUsername().isBlank() || !Pattern.matches("^(?=.*[a-zA-Z])(?=.*\\d).{10}$" , userRequest.getUsername())){
        //     throw new RuntimeException("ce champ doit comporter des chiffres et la taille egale a 10");
        // }
        String username = userRequest.getUsername();
        if (username.isBlank() || username.length() != 10) {
            throw new RuntimeException("Le nom d'utilisateur ne peut pas être vide et doit contenir exactement 10 caractères.");
        }
    Users user = Users.builder()
                .username(userRequest.getUsername())
                .firstname(userRequest.getFirstname())
                .lastname(userRequest.getLastname())
                .password(userRequest.getPassword())
                .build();
            user = userRepository.save(user);
            return user;
    }

    @Override
    public Optional<Users> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public Users findUsers(String username) {
        Users users = this.findByUsername(username).orElseThrow(null);
        return users;
    }

    @Override
    public Users getCurrentUserUsers() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        return this.findUsers(authentication.getName());
    }



    @Override
       public List<Users> findAll() {
        return userRepository.findAll();
    }



    
 @Override
 public List<UserDTO> getUsersByRoleClient() {
   // Récupérer tous les utilisateurs de la base de données avec le rôle "EMPLOYEE"
   Iterable<Users> allUsers = userRepository.findAll();

   // Initialiser une liste pour stocker les utilisateurs ayant le rôle "employé"
   List<UserDTO> clientUsers = new ArrayList<>();

   // Parcourir les utilisateurs et filtrer ceux ayant le rôle "employé"
   for (Users user : allUsers) {
       if (user.getRole() != null && user.getRole().getLibelle() == TypesRoles.CLIENT) {
           // Créer un nouvel objet InfoDTO avec les champs requis
           UserDTO userInfo = new UserDTO(user.getId_user(),user.getFirstname(),user.getLastname(), user.getUsername(),user.getPassword(),user.getTelephone(), user.getRole().getLibelle());
           // Ajouter l'utilisateur filtré à la liste des utilisateurs employés
           clientUsers.add(userInfo);
       }
   }

   return clientUsers;
}



    // @Override
    // public List<Users> findAll() {
    //     return userRepository.findAllByOrderById_userDesc();
    // }


//    @Autowired
//    private UserRepository userRepository;
//
//    @Override
//    public  UserDTO createUser(SignupRequest signupRequest){
//        User user = new User();
//        user.setFirstname(signupRequest.getFirstname());
//        user.setLastname(signupRequest.getLastname());
//        user.setPassword(new BCryptPasswordEncoder().encode(signupRequest.getPassword()));
//        User  createdUser=  userRepository.save(user) ;
//        System.out.println(user);
//        UserDTO userDTO = new UserDTO();
//        userDTO.setUsername(createdUser.getUsername());
//        userDTO.setFirstname(createdUser.getFirstname());
//        userDTO.setPassword(createdUser.getPassword());
//        return userDTO;
//
//
//    }
}
