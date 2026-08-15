package com.cricket.model;

public class Scorecard {
    private int    id;
    private int    matchId;
    private String matchSummary;
    private int    teamId;
    private String teamName;
    private int    totalRuns;
    private int    totalWickets;
    private double totalOvers;
    private int    extras;

    public Scorecard() {}

    public int getId()          { return id; }
    public void setId(int id)   { this.id = id; }

    public int getMatchId()                { return matchId; }
    public void setMatchId(int matchId)    { this.matchId = matchId; }

    public String getMatchSummary()                    { return matchSummary; }
    public void setMatchSummary(String matchSummary)   { this.matchSummary = matchSummary; }

    public int getTeamId()               { return teamId; }
    public void setTeamId(int teamId)    { this.teamId = teamId; }

    public String getTeamName()                { return teamName; }
    public void setTeamName(String teamName)   { this.teamName = teamName; }

    public int getTotalRuns()                { return totalRuns; }
    public void setTotalRuns(int totalRuns)  { this.totalRuns = totalRuns; }

    public int getTotalWickets()                   { return totalWickets; }
    public void setTotalWickets(int totalWickets)  { this.totalWickets = totalWickets; }

    public double getTotalOvers()                  { return totalOvers; }
    public void setTotalOvers(double totalOvers)   { this.totalOvers = totalOvers; }

    public int getExtras()             { return extras; }
    public void setExtras(int extras)  { this.extras = extras; }
}
