package com.tournament.client;

import com.tournament.facade.TournamentFacade;

public class Main {
    public static void main(String[] args) {
        // El cliente SOLO interactúa con el Facade
        // No necesita conocer los subsistemas internos
        
        TournamentFacade tournament = new TournamentFacade();
        
        // Crear torneo con equipos
        tournament.createTournament("Copa Universitaria 2025",
            "Real Madrid", 
            "Barcelona", 
            "Bayern Munich", 
            "PSG"
        );
        
        // Mostrar fixture generado
        tournament.showFixture();
        
        // Simular jornada 1
        System.out.println("\n" + "=".repeat(70));
        System.out.println("⚽ JORNADA 1");
        System.out.println("=".repeat(70));
        tournament.registerMatchResult("Real Madrid", 3, "Barcelona", 2);
        tournament.registerMatchResult("Bayern Munich", 1, "PSG", 1);
        
        // Consultar tabla después de jornada 1
        tournament.consultStandings();
        
        // Simular jornada 2
        System.out.println("\n" + "=".repeat(70));
        System.out.println("⚽ JORNADA 2");
        System.out.println("=".repeat(70));
        tournament.registerMatchResult("Real Madrid", 2, "Bayern Munich", 0);
        tournament.registerMatchResult("Barcelona", 4, "PSG", 1);
        
        // Consultar tabla después de jornada 2
        tournament.consultStandings();
        
        // Simular jornada 3 (última ronda)
        System.out.println("\n" + "=".repeat(70));
        System.out.println("⚽ JORNADA 3");
        System.out.println("=".repeat(70));
        tournament.registerMatchResult("Real Madrid", 1, "PSG", 0);
        tournament.registerMatchResult("Barcelona", 2, "Bayern Munich", 2);
        
        // Generar reporte final del torneo
        tournament.generateFinalReport();
    }
}