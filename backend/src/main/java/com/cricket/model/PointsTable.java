package com.cricket.model;

public class PointsTable {
    private int    id;
    private int    tournamentId;
    private String tournamentName;
    private int    teamId;
    private String teamName;
    private int    matchesPlayed;
    private int    wins;
    private int    losses;
    private int    ties;
    private int    noResult;
    private int    points;
    private double nrr;

    public PointsTable() {}

    public int getId()          { return id; }
    public void setId(int id)   { this.id = id; }

    public int getTournamentId()                   { return tournamentId; }
    public void setTournamentId(int tournamentId)  { this.tournamentId = tournamentId; }

    public String getTournamentName()                      { return tournamentName; }
    public void setTournamentName(String tournamentName)   { this.tournamentName = tournamentName; }

    public int getTeamId()               { return teamId; }
    public void setTeamId(int teamId)    { this.teamId = teamId; }

    public String getTeamName()                { return teamName; }
    public void setTeamName(String teamName)   { this.teamName = teamName; }

    public int getMatchesPlayed()                      { return matchesPlayed; }
    public void setMatchesPlayed(int matchesPlayed)    { this.matchesPlayed = matchesPlayed; }

    public int getWins()           { return wins; }
    public void setWins(int wins)  { this.wins = wins; }

    public int getLosses()               { return losses; }
    public void setLosses(int losses)    { this.losses = losses; }

    public int getTies()           { return ties; }
    public void setTies(int ties)  { this.ties = ties; }

    public int getNoResult()               { return noResult; }
    public void setNoResult(int noResult)  { this.noResult = noResult; }

    public int getPoints()             { return points; }
    public void setPoints(int points)  { this.points = points; }

    public double getNrr()           { return nrr; }
    public void setNrr(double nrr)   { this.nrr = nrr; }
}
