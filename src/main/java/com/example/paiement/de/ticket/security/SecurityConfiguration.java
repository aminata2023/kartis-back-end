
package com.example.paiement.de.ticket.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfiguration(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf
                .disable())
                .authorizeHttpRequests(authorize -> authorize
                                .requestMatchers("/auth/**").permitAll()
                                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html", "/webjars/**", "/swagger-resources/**").permitAll()
                                .requestMatchers("/api/v1/getAll", "/api/v1/reservation/read", "/api/password/forgot","/api/password/verify-otp", "/api/password/reset" ).permitAll()


                                .requestMatchers("/api/v1/ville/findAll").permitAll()
                                .requestMatchers("/api/v1/destination/findAll").hasAnyAuthority("ROLE_ADMINISTRATEUR","ROLE_CLIENT")
                             
                                
                                //CONNEXION DE TOUTES LES PARTIES PRENANTES
                                .requestMatchers("/auth/login").permitAll()
                                //CONNEXION DE TOUTES LES PARTIES PRENANTES
                                .requestMatchers("/auth/logout").permitAll()

                                        //Création de compte client
                                    .requestMatchers("/auth/signupClient").permitAll()                           
                                
                                  //Création de compte administrateur et gestionnaire de voyage
                                  .requestMatchers("/auth/signupAdmin").permitAll()

                                  //modification des identifiants de son compte(cas de mot de passe oublié)
                                  .requestMatchers("/auth/update").permitAll()  


                                //ROUTES DE L'ADMINISTRATEUR 

                                  
                                  
                                    //enregistrer sa gare 
                                    .requestMatchers("/gare/enregistrer_gare").hasAuthority("ROLE_ADMINISTRATEUR")
                                    //Voir les infos sur sa gare 
                                    .requestMatchers("/gare/info_gare").hasAuthority("ROLE_ADMINISTRATEUR")
                                    //enregistrer les différents car 
                                    .requestMatchers("/car/enregistrer_car").hasAuthority("ROLE_ADMINISTRATEUR")
                                    //afficher la liste des cars disponible dans sa gare   
                                    .requestMatchers("/car/info_car").hasAuthority("ROLE_ADMINISTRATEUR")
                                    //enregistrer les voyages
                                    .requestMatchers("/api/v1/voyage/programmer_voyage").hasAuthority("ROLE_ADMINISTRATEUR")
                                    //Assigner les cars
                                    .requestMatchers("/api/v1/voyage/assigner_car").hasAuthority("ROLE_ADMINISTRATEUR")
                                    
                                    //voir la liste des voyages programmés
                                    .requestMatchers("/api/v1/voyage/liste_voyage").hasAuthority("ROLE_ADMINISTRATEUR")

                                    .requestMatchers("/api/v1/paiement/scanner_ticket").hasAuthority("ROLE_ADMINISTRATEUR")

                                //ROUTE DU CLIENT

                                 
                                 
                                    //voir la liste des voyages pour pouvoir payer un ticket
                                    .requestMatchers("/api/v1/voyage/liste_voyages_disponibles").hasAuthority("ROLE_CLIENT")
                                    //Paiement de ticket
                                    .requestMatchers("/api/v1/paiement/payer_ticket").hasAuthority("ROLE_CLIENT")
                                    //voir l'historique de ses paiements 
                                    .requestMatchers("/api/v1/paiement/Historique_paiement").hasAuthority("ROLE_CLIENT")

                                    // //payer une reservation
                                    // .requestMatchers("/api/v1/reservation/PayerReservation").permitAll()
                                    // //voir l'historique de ses reservations
                                    // .requestMatchers("/api/v1/reservation/infoUser").permitAll()
  
     
     
                                // .requestMatchers("/api/v1/compagnie/creerCompanie").permitAll() 
                                // .requestMatchers("/api/v1/compagnie/ListCompagnie").permitAll()
                                // .requestMatchers("/api/v1/voyage/SupprimerVoyage").permitAll()
                                // .requestMatchers("/api/v1/voyage/changerStatut").permitAll()
                                // .requestMatchers("/api/v1/voyage/VoyageDuJour").permitAll()
                                ////////////////API  pour afficher la liste des comptes 
                                // .requestMatchers("/api/v1/getAll").permitAll()
                                // .requestMatchers("/api/v1/users/Gestionnaire").permitAll()
                                // .requestMatchers("/api/v1/users/Client").permitAll()
         
                                .anyRequest().authenticated()
                )
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .cors(cors -> cors.configurationSource(corsConfigurationSource()));

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration(); 
        configuration.setAllowedOrigins(List.of("https://vps106524.serveur-vps.net"));

        configuration.setAllowedMethods(List.of("GET", "POST"));
        configuration.setAllowedHeaders(List.of("Authorization", "Content-Type", "Accept", "X-Requested-With"));


        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

}