package com.tournament.facade;

import com.tournament.subsystems.*;
import java.util.Arrays;
import java.util.List;

public class TournamentFacade {
    // Instancias de todos los subsistemas
    private TeamManagement teamManagement;
    private FixtureGenerator fixtureGenerator;
    private StatisticsCalculator statisticsCalculator;
    private NotificationSystem notificationSystem;
    private ReportGenerator reportGenerator;
    
    private String tournamentName;
    
    // Constructor: Inicializa todos los subsistemas
    public TournamentFacade() {
        this.teamManagement = new TeamManagement();
        this.fixtureGenerator = new FixtureGenerator();
        this.statisticsCalculator = new StatisticsCalculator();
        this.notificationSystem = new NotificationSystem();
        this.reportGenerator = new ReportGenerator();
    }
    
    // MÉTODO SIMPLIFICADO #1: Crear torneo completo
    public void createTournament(String name, String... teams) {
        this.tournamentName = name;
        System.out.println("\n🏆 Creando torneo: " + name);
        System.out.println("👥 Número de equipos: " + teams.length);
        
        // Paso 1: Registrar todos los equipos
        System.out.println("\n📝 Registrando equipos...");
        for (String team : teams) {
            teamManagement.registerTeam(team);
            statisticsCalculator.initializeTeam(team);
        }
        
        // Paso 2: Generar fixture de partidos
        List<String> teamList = Arrays.asList(teams);
        fixtureGenerator.generateMatches(teamList);
        fixtureGenerator.assignDates();
        
        // Paso 3: Notificar inicio del torneo
        notificationSystem.notifyTournamentStart(name);
        
        System.out.println("\n✅ Torneo creado exitosamente\n");
    }
    
    // MÉTODO SIMPLIFICADO #2: Registrar resultado de un partido
    public void registerMatchResult(String team1, int goals1, String team2, int goals2) {
        System.out.println("\n⚽ Registrando resultado del partido...");
        
        // Paso 1: Registrar resultado en las estadísticas
        statisticsCalculator.registerResult(team1, goals1, team2, goals2);
        
        // Paso 2: Notificar el resultado
        notificationSystem.notifyResult(team1, goals1, team2, goals2);
        
        // Paso 3: Notificar actualización de tabla
        notificationSystem.notifyTableUpdate();
    }
    
    // MÉTODO SIMPLIFICADO #3: Consultar tabla de posiciones
    public void consultStandings() {
        reportGenerator.generateStandingsTable(statisticsCalculator.getTable());
    }
    
    // MÉTODO SIMPLIFICADO #4: Generar reporte final del torneo
    public void generateFinalReport() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("📋 REPORTE FINAL DEL TORNEO: " + tournamentName);
        System.out.println("=".repeat(70));
        
        // Generar estadísticas completas
        reportGenerator.generateStatisticsReport(statisticsCalculator.getTable());
        
        // Generar tabla final de posiciones
        reportGenerator.generateStandingsTable(statisticsCalculator.getTable());
        
        System.out.println("\n🏁 Fin del reporte del torneo");
    }
    
    // Método adicional: Obtener fixture
    public void showFixture() {
        System.out.println("\n📅 FIXTURE DEL TORNEO");
        System.out.println("=".repeat(50));
        var matches = fixtureGenerator.getFixture();
        int matchNumber = 1;
        for (var match : matches) {
            System.out.println("Partido " + matchNumber + ": " 
                + match.getTeam1() + " vs " + match.getTeam2() 
                + " - " + match.getDate());
            matchNumber++;
        }
        System.out.println("=".repeat(50));
    }
}