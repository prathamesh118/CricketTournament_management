package com.cricket.model;

public class Team {
    private int    id;
    private String name;
    private String shortName;
    private String coach;
    private String homeGround;

    public Team() {}

    public Team(int id, String name, String shortName, String coach, String homeGround) {
        this.id = id; this.name = name; this.shortName = shortName;
        this.coach = coach; this.homeGround = homeGround;
    }

    public int getId()          { return id; }
    public void setId(int id)   { this.id = id; }

    public String getName()            { return name; }
    public void setName(String name)   { this.name = name; }

    public String getShortName()               { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }

    public String getCoach()             { return coach; }
    public void setCoach(String coach)   { this.coach = coach; }

    public String getHomeGround()                  { return homeGround; }
    public void setHomeGround(String homeGround)   { this.homeGround = homeGround; }
}
