package com.example.paiement.de.ticket.security;

import com.example.paiement.de.ticket.service.JwtService;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final HandlerExceptionResolver handlerExceptionResolver;

    private final JwtService jwtService;
   
    private final UserDetailsService userDetailsService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserDetailsService userDetailsService,
            HandlerExceptionResolver handlerExceptionResolver
    ) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.handlerExceptionResolver = handlerExceptionResolver;
    }

 

//     @Override
// protected void doFilterInternal(
//         @NonNull HttpServletRequest request,
//         @NonNull HttpServletResponse response,
//         @NonNull FilterChain filterChain
// ) throws ServletException, IOException {
//     final String authHeader = request.getHeader("Authorization");

//     if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//         filterChain.doFilter(request, response);
//         return;
//     }

//     try {
//         final String jwt = authHeader.substring(7);
//         final String userEmail = jwtService.extractUsername(jwt);

//         Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

//         if (userEmail != null && authentication == null) {
//             UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

//             if (jwtService.isTokenValid(jwt, userDetails)) {
//                 UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
//                         userDetails,
//                         null,
//                         userDetails.getAuthorities()
//                 );

//                 authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//                 SecurityContextHolder.getContext().setAuthentication(authToken);
//             } else {
//                 // Token expiré ou invalide
//                 response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); // Code HTTP 401
//                 response.getWriter().write("Token expiré");
//                 return;
//             }
//         }

//         filterChain.doFilter(request, response);
//     } catch (Exception exception) {
//         handlerExceptionResolver.resolveException(request, response, null, exception);
//     }
// }

@Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {
        final String authHeader = request.getHeader("Authorization");

        // Vérification de la présence du token dans l'en-tête Authorization
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        final String jwtToken = authHeader.substring(7); // Extraction du token sans "Bearer "
        try {
            final String username = jwtService.extractUsername(jwtToken);

            // Vérification que l'utilisateur n'est pas déjà authentifié
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                // Vérification de la validité du token
                if (jwtService.isTokenValid(jwtToken, userDetails)) {
                    // Authentification réussie, configuration du contexte de sécurité
                    UsernamePasswordAuthenticationToken authenticationToken = 
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                    authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                } else {
                    // Token expiré ou invalide
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.getWriter().write("Token expiré ou invalide");
                    return;
                }
            }
        } catch (ExpiredJwtException e) {
            // Token expiré
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Token expire");
            return;
        } catch (JwtException e) {
            // Token invalide
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Token invalide");
            return;
        }

        // Passer la requête au prochain filtre si le token est valide
        filterChain.doFilter(request, response);
    }

}

