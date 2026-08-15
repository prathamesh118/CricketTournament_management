package com.cricket.model;

public class Player {
    private int    id;
    private String name;
    private int    teamId;
    private String teamName;
    private String role;
    private String battingStyle;
    private String bowlingStyle;
    private String nationality;
    private int    age;
    private int    jerseyNumber;

    public Player() {}

    public int getId()          { return id; }
    public void setId(int id)   { this.id = id; }

    public String getName()            { return name; }
    public void setName(String name)   { this.name = name; }

    public int getTeamId()             { return teamId; }
    public void setTeamId(int teamId)  { this.teamId = teamId; }

    public String getTeamName()                { return teamName; }
    public void setTeamName(String teamName)   { this.teamName = teamName; }

    public String getRole()            { return role; }
    public void setRole(String role)   { this.role = role; }

    public String getBattingStyle()                    { return battingStyle; }
    public void setBattingStyle(String battingStyle)   { this.battingStyle = battingStyle; }

    public String getBowlingStyle()                    { return bowlingStyle; }
    public void setBowlingStyle(String bowlingStyle)   { this.bowlingStyle = bowlingStyle; }

    public String getNationality()                 { return nationality; }
    public void setNationality(String nationality) { this.nationality = nationality; }

    public int getAge()          { return age; }
    public void setAge(int age)  { this.age = age; }

    public int getJerseyNumber()                 { return jerseyNumber; }
    public void setJerseyNumber(int jerseyNumber){ this.jerseyNumber = jerseyNumber; }
}
