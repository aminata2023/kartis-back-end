package com.example.paiement.de.ticket.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

@Table(name = "users")
public class Users extends BaseEntity implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    private long id_user;


    @NotEmpty
    @Size(min = 3, message = "le nom doit contenir au moins trois caractere !")

    private String firstname;

  
    @Size(min = 3, message = "le prenom doit contenir au moins trois caractere !")
    private String lastname;

    //username identifiant pour se connecter
   
    private String username;

    private String telephone;

    //@Size(min = 6, max = 10, message = "veuillez saisir un mot de passe compris entre 6 et 10")
  //  @Column(name = "password", unique = true)
    private String password;
   
    private Boolean actif = true;


    @ManyToOne
    @JoinColumn(name = "id_role", nullable = false)
      @JsonIgnore // Ignore ce champ lors de la sérialisation JSON
    private Roles role;

 


    // Relation avec la classe voyage
    @OneToMany(mappedBy = "users", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL)
            List<Voyage> voyage;

    // Relation avec la classe car
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL)
            List<Car> car;

              // Relation avec la classe gare
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY,
    cascade = CascadeType.ALL)
    List<Gare> gare;


  // Relation avec la classe reservation
  @OneToMany(mappedBy = "user", fetch = FetchType.LAZY,
  cascade = CascadeType.ALL)
  List<Reservation> reservation;

      // Relation avec la classe voyage
      @OneToMany(mappedBy = "user", fetch = FetchType.LAZY,
      cascade = CascadeType.ALL)
      List<Paiement> paiement;



  

  
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + this.role.getLibelle().name()));
    }


    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}

