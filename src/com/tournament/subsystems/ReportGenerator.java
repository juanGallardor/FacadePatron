package com.tournament.subsystems;

import com.tournament.model.Team;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class ReportGenerator {
    
    // Método para generar reporte de estadísticas
    public void generateStatisticsReport(Map<String, Team> table) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("📊 REPORTE DE ESTADÍSTICAS DEL TORNEO");
        System.out.println("=".repeat(70));
        
        for (Team team : table.values()) {
            System.out.println("\n🔹 Equipo: " + team.getName());
            System.out.println("   Partidos Jugados: " + team.getMatchesPlayed());
            System.out.println("   Victorias: " + team.getWins());
            System.out.println("   Empates: " + team.getDraws());
            System.out.println("   Derrotas: " + team.getLosses());
            System.out.println("   Goles a Favor: " + team.getGoalsFor());
            System.out.println("   Goles en Contra: " + team.getGoalsAgainst());
            System.out.println("   Diferencia de Goles: " + team.getGoalDifference());
            System.out.println("   Puntos: " + team.getPoints());
        }
    }
    
    // Método para generar tabla de posiciones
    public void generateStandingsTable(Map<String, Team> table) {
        System.out.println("\n" + "=".repeat(90));
        System.out.println("🏆 TABLA DE POSICIONES");
        System.out.println("=".repeat(90));
        
        // Ordenar equipos por puntos, luego por diferencia de goles
        List<Team> sortedTeams = new ArrayList<>(table.values());
        Collections.sort(sortedTeams, new Comparator<Team>() {
            @Override
            public int compare(Team t1, Team t2) {
                // Primero por puntos (descendente)
                if (t1.getPoints() != t2.getPoints()) {
                    return t2.getPoints() - t1.getPoints();
                }
                // Si tienen mismos puntos, por diferencia de goles (descendente)
                return t2.getGoalDifference() - t1.getGoalDifference();
            }
        });
        
        // Mostrar encabezado
        System.out.printf("%-5s %-20s %-5s %-5s %-5s %-5s %-5s %-5s %-5s %-5s%n",
            "Pos", "Equipo", "PJ", "G", "E", "P", "GF", "GC", "DG", "Pts");
        System.out.println("-".repeat(90));
        
        // Mostrar equipos
        int position = 1;
        for (Team team : sortedTeams) {
            System.out.printf("%-5d %-20s %-5d %-5d %-5d %-5d %-5d %-5d %-5d %-5d%n",
                position,
                team.getName(),
                team.getMatchesPlayed(),
                team.getWins(),
                team.getDraws(),
                team.getLosses(),
                team.getGoalsFor(),
                team.getGoalsAgainst(),
                team.getGoalDifference(),
                team.getPoints());
            position++;
        }
        System.out.println("=".repeat(90));
    }
}