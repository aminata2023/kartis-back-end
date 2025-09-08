package com.example.paiement.de.ticket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.List;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "voyage")
public class Voyage extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_voyage")
    private long id_voyage;

   // @Column(name = "numeroVoyage" , unique = true, length = 50, nullable = false)
    private String numeroVoyage;


    private Long tarif;

    @Temporal(TemporalType.DATE)
    private Date dateDepart;
    private LocalTime heure_depart;

    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    private Users  users;

    
    @ManyToOne
    @JoinColumn(name = "id_gare", nullable = false)
    private Gare  gare;

    @ManyToOne
    @JoinColumn(name = "id_destination", nullable = false)
    private Destination  destination;

    @ManyToOne
    @JoinColumn(name = "id_car")
    private Car  car;

  // Relation avec la classe voyage
  @OneToMany(mappedBy = "voyage", fetch = FetchType.LAZY,
  cascade = CascadeType.ALL)
  List<Reservation> reservation;

    // Relation avec la classe voyage
    @OneToMany(mappedBy = "voyage", fetch = FetchType.LAZY,
    cascade = CascadeType.ALL)
    List<Paiement> paiement;
      
    

 // Méthode de conversion pour le format "HH'h' : mm"
    public static LocalTime convertToLocalTime(String timeString) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH'h' : mm");
            return LocalTime.parse(timeString, formatter);
        } catch (DateTimeParseException e) {
            throw new RuntimeException("Le format de l'heure est invalide: " + timeString, e);
        }
    }

 


 
}
