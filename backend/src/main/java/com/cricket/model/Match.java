package com.cricket.model;

public class Match {
    private int     id;
    private int     tournamentId;
    private String  tournamentName;
    private int     team1Id;
    private String  team1Name;
    private int     team2Id;
    private String  team2Name;
    private int     venueId;
    private String  venueName;
    private String  matchDate;
    private String  matchType;
    private String  status;
    private Integer winnerId;
    private String  winnerName;
    private Integer tossWinnerId;
    private String  tossDecision;
    private String  resultSummary;

    public Match() {}

    public int getId()          { return id; }
    public void setId(int id)   { this.id = id; }

    public int getTournamentId()                   { return tournamentId; }
    public void setTournamentId(int tournamentId)  { this.tournamentId = tournamentId; }

    public String getTournamentName()                      { return tournamentName; }
    public void setTournamentName(String tournamentName)   { this.tournamentName = tournamentName; }

    public int getTeam1Id()                { return team1Id; }
    public void setTeam1Id(int team1Id)    { this.team1Id = team1Id; }

    public String getTeam1Name()               { return team1Name; }
    public void setTeam1Name(String team1Name) { this.team1Name = team1Name; }

    public int getTeam2Id()                { return team2Id; }
    public void setTeam2Id(int team2Id)    { this.team2Id = team2Id; }

    public String getTeam2Name()               { return team2Name; }
    public void setTeam2Name(String team2Name) { this.team2Name = team2Name; }

    public int getVenueId()                { return venueId; }
    public void setVenueId(int venueId)    { this.venueId = venueId; }

    public String getVenueName()               { return venueName; }
    public void setVenueName(String venueName) { this.venueName = venueName; }

    public String getMatchDate()               { return matchDate; }
    public void setMatchDate(String matchDate) { this.matchDate = matchDate; }

    public String getMatchType()               { return matchType; }
    public void setMatchType(String matchType) { this.matchType = matchType; }

    public String getStatus()              { return status; }
    public void setStatus(String status)   { this.status = status; }

    public Integer getWinnerId()               { return winnerId; }
    public void setWinnerId(Integer winnerId)  { this.winnerId = winnerId; }

    public String getWinnerName()                  { return winnerName; }
    public void setWinnerName(String winnerName)   { this.winnerName = winnerName; }

    public Integer getTossWinnerId()                   { return tossWinnerId; }
    public void setTossWinnerId(Integer tossWinnerId)  { this.tossWinnerId = tossWinnerId; }

    public String getTossDecision()                    { return tossDecision; }
    public void setTossDecision(String tossDecision)   { this.tossDecision = tossDecision; }

    public String getResultSummary()                   { return resultSummary; }
    public void setResultSummary(String resultSummary) { this.resultSummary = resultSummary; }
}
