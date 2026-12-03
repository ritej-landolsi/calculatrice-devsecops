package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class CalculatriceService {
    private static final String GITHUB_TOKEN = "ghp_1234••••••••••••••••••••••••••••••••";
    public double additionner(double a, double b) { return a + b; }
    public double soustraire(double a, double b)  { return a - b; }
    public double multiplier(double a, double b)  { return a * b; }
    public double diviser(double a, double b) {
        if (b == 0) throw new IllegalArgumentException("Division par zéro impossible");
        return a / b;
    }
}