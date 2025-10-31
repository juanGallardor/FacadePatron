package com.tournament.model;

public class Match {
    private String team1;
    private String team2;
    private String date;
    private boolean played;
    private int goalsTeam1;
    private int goalsTeam2;
    
    // Constructor
    public Match(String team1, String team2, String date) {
        this.team1 = team1;
        this.team2 = team2;
        this.date = date;
        this.played = false;
        this.goalsTeam1 = 0;
        this.goalsTeam2 = 0;
    }
    
    // Getters y Setters
    public String getTeam1() {
        return team1;
    }
    
    public void setTeam1(String team1) {
        this.team1 = team1;
    }
    
    public String getTeam2() {
        return team2;
    }
    
    public void setTeam2(String team2) {
        this.team2 = team2;
    }
    
    public String getDate() {
        return date;
    }
    
    public void setDate(String date) {
        this.date = date;
    }
    
    public boolean isPlayed() {
        return played;
    }
    
    public void setPlayed(boolean played) {
        this.played = played;
    }
    
    public int getGoalsTeam1() {
        return goalsTeam1;
    }
    
    public void setGoalsTeam1(int goalsTeam1) {
        this.goalsTeam1 = goalsTeam1;
    }
    
    public int getGoalsTeam2() {
        return goalsTeam2;
    }
    
    public void setGoalsTeam2(int goalsTeam2) {
        this.goalsTeam2 = goalsTeam2;
    }
}