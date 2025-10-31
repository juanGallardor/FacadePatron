package com.tournament.model;

public class Statistics {
    private String teamName;
    private int position;
    private int points;
    private int goalDifference;
    
    // Constructor
    public Statistics(String teamName, int position, int points, int goalDifference) {
        this.teamName = teamName;
        this.position = position;
        this.points = points;
        this.goalDifference = goalDifference;
    }
    
    // Getters y Setters
    public String getTeamName() {
        return teamName;
    }
    
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
    
    public int getPosition() {
        return position;
    }
    
    public void setPosition(int position) {
        this.position = position;
    }
    
    public int getPoints() {
        return points;
    }
    
    public void setPoints(int points) {
        this.points = points;
    }
    
    public int getGoalDifference() {
        return goalDifference;
    }
    
    public void setGoalDifference(int goalDifference) {
        this.goalDifference = goalDifference;
    }
}