package com.example.demo;

import java.io.IOException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Ajoute les en-têtes HTTP de sécurité à toutes les réponses.
 * Corrige les alertes OWASP ZAP 10021, 10049 et 90004.
 */
@Component
public class SecurityHeadersFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {

        // ZAP 10021 : empêche le navigateur de deviner le type de contenu
        response.setHeader("X-Content-Type-Options", "nosniff");

        // ZAP 10049 : interdit la mise en cache des réponses de l'API
        response.setHeader("Cache-Control", "no-store");

        // ZAP 90004 : seules les pages du même site peuvent lire nos réponses
        response.setHeader("Cross-Origin-Resource-Policy", "same-origin");

        chain.doFilter(request, response);
    }
}