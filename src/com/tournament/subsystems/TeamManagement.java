package com.tournament.subsystems;

import com.tournament.model.Team;
import java.util.ArrayList;
import java.util.List;

public class TeamManagement {
    private List<Team> teams;
    
    // Constructor
    public TeamManagement() {
        this.teams = new ArrayList<>();
    }
    
    // Método para registrar un equipo
    public void registerTeam(String name) {
        Team team = new Team(name);
        teams.add(team);
        System.out.println("✅ Equipo registrado: " + name);
    }
    
    // Método para validar un equipo
    public boolean validateTeam(String name) {
        for (Team team : teams) {
            if (team.getName().equals(name)) {
                return true;
            }
        }
        return false;
    }
    
    // Método para obtener la lista de equipos
    public List<Team> getTeams() {
        return teams;
    }
    
    // Método para obtener un equipo por nombre
    public Team getTeamByName(String name) {
        for (Team team : teams) {
            if (team.getName().equals(name)) {
                return team;
            }
        }
        return null;
    }
}