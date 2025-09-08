package com.example.paiement.de.ticket.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@Table(name = "paiement")
public class Paiement extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_paiement")
    private long id_paiement;
    
   // @Column(name = "numero", length = 50, unique = true, nullable = false)
    private String numero;

    private Long montant;
    private Long nbre_place;
    private Boolean Scann;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;



    @ManyToOne
    @JoinColumn(name = "voyage_id")
    private Voyage voyage;

   


    @ManyToOne
    @JoinColumn(name = "id_statutpaiement", nullable = false)
    private StatutPaiement statutpaiement;


    @OneToMany(mappedBy = "paiement", fetch = FetchType.LAZY,
    cascade = CascadeType.ALL)
    List<Reservation> reservation;

 

}
