package com.example.paiement.de.ticket.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "car")
public class Car {
      @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
      @Column(name = "id_car")
    private long id_car;

    private String num_car;
    private String imma_car;
    private String nom_chauffeur;
    private Long nbre_place;
    private List<String> siegesDisponibles; // Liste des numéros de sièges disponibles
    
    @ManyToOne
    @JoinColumn(name = "gare_id", nullable = false)
    private Gare gare;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;

    // @ManyToOne
    // @JoinColumn(name = "compagnie_id", nullable = false)
    // private Compagnie compagnie;

     // Relation avec la classe voyage
     @OneToMany(mappedBy = "car", fetch = FetchType.LAZY,
     cascade = CascadeType.ALL)
private List<Voyage> voyage;

 // Méthode pour retirer un siège de la liste des sièges disponibles
 public void retirerSiege(String numeroSiege) {
  siegesDisponibles.remove(numeroSiege);
  nbre_place--; // Décrémenter le nombre de places disponibles
}




}
