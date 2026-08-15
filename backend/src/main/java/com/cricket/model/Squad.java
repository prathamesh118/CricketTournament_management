package com.cricket.model;

public class Squad {
    private int    id;
    private int    tournamentId;
    private String tournamentName;
    private int    teamId;
    private String teamName;
    private int    playerId;
    private String playerName;
    private String squadRole;

    public Squad() {}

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

    public int getPlayerId()               { return playerId; }
    public void setPlayerId(int playerId)  { this.playerId = playerId; }

    public String getPlayerName()                  { return playerName; }
    public void setPlayerName(String playerName)   { this.playerName = playerName; }

    public String getSquadRole()               { return squadRole; }
    public void setSquadRole(String squadRole) { this.squadRole = squadRole; }
}
