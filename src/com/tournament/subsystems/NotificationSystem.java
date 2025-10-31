package com.tournament.subsystems;

public class NotificationSystem {
    
    // Método para notificar el inicio del torneo
    public void notifyTournamentStart(String tournamentName) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📢 NOTIFICACIÓN: El torneo '" + tournamentName + "' ha iniciado");
        System.out.println("=".repeat(60));
    }
    
    // Método para notificar el próximo partido
    public void notifyNextMatch(String team1, String team2) {
        System.out.println("⚽ Próximo partido: " + team1 + " vs " + team2);
    }
    
    // Método para notificar el resultado de un partido
    public void notifyResult(String team1, int goals1, String team2, int goals2) {
        System.out.println("🏆 Resultado registrado: " + team1 + " " 
            + goals1 + " - " + goals2 + " " + team2);
    }
    
    // Método para notificar actualización de la tabla
    public void notifyTableUpdate() {
        System.out.println("📊 Tabla de posiciones actualizada");
    }
}