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

import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "gare")
public class Gare {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_gare")
    private long id_gare;

    private String nom_gare;
    private String nom_compagnie;
    @ManyToOne
    @JoinColumn(name = "ville_id", nullable = false)
    private Ville ville;
    // Relation avec la classe car
@OneToMany(mappedBy = "gare", fetch = FetchType.LAZY,
cascade = CascadeType.ALL)
 private List<Car> car;
 // Relation avec la classe voyage
         @OneToMany(mappedBy = "gare", fetch = FetchType.LAZY,
         cascade = CascadeType.ALL)
 private List<Voyage> voyage;
@ManyToOne
@JoinColumn(name = "user_id", nullable = false)
private Users user;


}
