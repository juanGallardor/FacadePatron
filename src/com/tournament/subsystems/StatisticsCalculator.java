package com.tournament.subsystems;

import com.tournament.model.Team;
import java.util.HashMap;
import java.util.Map;

public class StatisticsCalculator {
    private Map<String, Team> statisticsTable;
    
    // Constructor
    public StatisticsCalculator() {
        this.statisticsTable = new HashMap<>();
    }
    
    // Método para inicializar un equipo en las estadísticas
    public void initializeTeam(String name) {
        Team team = new Team(name);
        statisticsTable.put(name, team);
    }
    
    // Método para registrar el resultado de un partido
    public void registerResult(String team1, int goals1, String team2, int goals2) {
        Team t1 = statisticsTable.get(team1);
        Team t2 = statisticsTable.get(team2);
        
        // Actualizar goles
        t1.setGoalsFor(t1.getGoalsFor() + goals1);
        t1.setGoalsAgainst(t1.getGoalsAgainst() + goals2);
        t2.setGoalsFor(t2.getGoalsFor() + goals2);
        t2.setGoalsAgainst(t2.getGoalsAgainst() + goals1);
        
        // Actualizar partidos jugados
        t1.setMatchesPlayed(t1.getMatchesPlayed() + 1);
        t2.setMatchesPlayed(t2.getMatchesPlayed() + 1);
        
        // Calcular resultado
        if (goals1 > goals2) {
            // Victoria para team1
            t1.setWins(t1.getWins() + 1);
            t1.setPoints(t1.getPoints() + 3);
            t2.setLosses(t2.getLosses() + 1);
        } else if (goals1 < goals2) {
            // Victoria para team2
            t2.setWins(t2.getWins() + 1);
            t2.setPoints(t2.getPoints() + 3);
            t1.setLosses(t1.getLosses() + 1);
        } else {
            // Empate
            t1.setDraws(t1.getDraws() + 1);
            t1.setPoints(t1.getPoints() + 1);
            t2.setDraws(t2.getDraws() + 1);
            t2.setPoints(t2.getPoints() + 1);
        }
    }
    
    // Método para calcular puntos
    public void calculatePoints() {
        // Los puntos ya se calculan en registerResult
        System.out.println("📊 Puntos calculados correctamente");
    }
    
    // Método para obtener la tabla de estadísticas
    public Map<String, Team> getTable() {
        return statisticsTable;
    }
}