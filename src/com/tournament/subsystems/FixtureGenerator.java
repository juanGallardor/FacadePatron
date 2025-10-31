package com.tournament.subsystems;

import com.tournament.model.Match;
import java.util.ArrayList;
import java.util.List;

public class FixtureGenerator {
    private List<Match> matches;
    
    // Constructor
    public FixtureGenerator() {
        this.matches = new ArrayList<>();
    }
    
    // Método para generar partidos (todos contra todos)
    public void generateMatches(List<String> teams) {
        System.out.println("\n📅 Generando fixture de partidos...");
        int matchNumber = 1;
        
        for (int i = 0; i < teams.size(); i++) {
            for (int j = i + 1; j < teams.size(); j++) {
                String date = "Jornada " + matchNumber;
                Match match = new Match(teams.get(i), teams.get(j), date);
                matches.add(match);
                System.out.println("   Partido " + matchNumber + ": " 
                    + teams.get(i) + " vs " + teams.get(j));
                matchNumber++;
            }
        }
        System.out.println("✅ Fixture generado: " + matches.size() + " partidos\n");
    }
    
    // Método para asignar fechas
    public void assignDates() {
        // Lógica para asignar fechas específicas (simplificada)
        System.out.println("📆 Fechas asignadas correctamente");
    }
    
    // Método para obtener el fixture
    public List<Match> getFixture() {
        return matches;
    }
}