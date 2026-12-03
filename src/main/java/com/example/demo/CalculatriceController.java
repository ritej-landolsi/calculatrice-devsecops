package com.example.demo;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calcul")
public class CalculatriceController {
    private final CalculatriceService service;

    public CalculatriceController(CalculatriceService service) { this.service = service; }

    @GetMapping("/addition")
    public Map<String, Object> addition(@RequestParam double a, @RequestParam double b) {
        return Map.of("operation", "addition", "resultat", service.additionner(a, b));
    }
    @GetMapping("/soustraction")
    public Map<String, Object> soustraction(@RequestParam double a, @RequestParam double b) {
        return Map.of("operation", "soustraction", "resultat", service.soustraire(a, b));
    }
    @GetMapping("/multiplication")
    public Map<String, Object> multiplication(@RequestParam double a, @RequestParam double b) {
        return Map.of("operation", "multiplication", "resultat", service.multiplier(a, b));
    }
    @GetMapping("/division")
    public Map<String, Object> division(@RequestParam double a, @RequestParam double b) {
        return Map.of("operation", "division", "resultat", service.diviser(a, b));
    }

    // Une division par 0 renvoie une erreur 400 propre, au lieu d'une erreur 500
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> erreur(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(Map.of("erreur", e.getMessage()));
    }
}