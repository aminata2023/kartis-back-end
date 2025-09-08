package com.example.paiement.de.ticket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import com.example.paiement.de.ticket.entity.Destination;
import com.example.paiement.de.ticket.entity.Roles;

import com.example.paiement.de.ticket.entity.TypesRoles;
import com.example.paiement.de.ticket.entity.Ville;
import com.example.paiement.de.ticket.repository.DestinationRepository;
import com.example.paiement.de.ticket.repository.RoleRepository;


import com.example.paiement.de.ticket.repository.VilleRepository;


@ComponentScan(basePackages = "com.example.paiement.de.ticket")

@SpringBootApplication
public class PaiementDeTicketApplication implements CommandLineRunner {

    @Autowired
    private VilleRepository villeRepository;
	@Autowired
	private RoleRepository roleRepository;



	@Autowired
	private DestinationRepository destinationRepository;





    public static void main(String[] args) {
        SpringApplication.run(PaiementDeTicketApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Ville ville1 = villeRepository.save(Ville.builder()
                .nom_Ville("Abidjan")
                 .nom_Commune("Abobo")
				 .nom_quartier("Cité")
                .build());
				Ville ville2 = villeRepository.save(Ville.builder()
                .nom_Ville("Yamoussoukro")
                .nom_Commune("Yamoussoukro")
                .nom_quartier("Centre")
                .build());
				Ville ville3 = villeRepository.save(Ville.builder()
                .nom_Ville("Bouaké")
                .nom_Commune("Bouaké")
                .nom_quartier("Gare")
                .build());
				Ville ville4 = villeRepository.save(Ville.builder()
                .nom_Ville("San-Pédro")
                .nom_Commune("San-Pédro")
                .nom_quartier("Port")
                .build());
				Ville ville5 = villeRepository.save(Ville.builder()
                .nom_Ville("Daloa")
                .nom_Commune("Daloa")
                .nom_quartier("Centre-ville")
                .build());

		Roles role1 = roleRepository.save(Roles.builder()
                .libelle(TypesRoles.ADMINISTRATEUR)
                .build());

        Roles role2 = roleRepository.save(Roles.builder()
                .libelle(TypesRoles.CLIENT)
                .build());



	// 	StatutPaiement statutPaiement1 = statutPaiementRepository.save(StatutPaiement.builder()
	// 	.libelle(StatutPaiementEnum.VALIDER)
	// 	.build());
	// 	StatutPaiement statutPaiement2 = statutPaiementRepository.save(StatutPaiement.builder()
	// 	.libelle(StatutPaiementEnum.IMPOSSIBLE)
	// 	.build());


     // Création des destinations
    destinationRepository.save(Destination.builder()
            .villeDepart(ville1)
            .villeArrivee(ville2)
            .build());
    destinationRepository.save(Destination.builder()
            .villeDepart(ville2)
            .villeArrivee(ville3)
            .build());
    destinationRepository.save(Destination.builder()
            .villeDepart(ville3)
            .villeArrivee(ville4)
            .build());
    destinationRepository.save(Destination.builder()
            .villeDepart(ville4)
            .villeArrivee(ville5)
            .build());
    destinationRepository.save(Destination.builder()
            .villeDepart(ville5)
            .villeArrivee(ville1)
            .build());
	
	}
}