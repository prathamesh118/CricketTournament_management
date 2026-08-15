package com.cricket.model;

public class Tournament {
    private int id;
    private String name;
    private String startDate;
    private String endDate;
    private String location;
    private String status;

    public Tournament() {}

    public Tournament(int id, String name, String startDate, String endDate, String location, String status) {
        this.id = id; this.name = name; this.startDate = startDate;
        this.endDate = endDate; this.location = location; this.status = status;
    }

    public int getId()            { return id; }
    public void setId(int id)     { this.id = id; }

    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }

    public String getStartDate()                 { return startDate; }
    public void setStartDate(String startDate)   { this.startDate = startDate; }

    public String getEndDate()               { return endDate; }
    public void setEndDate(String endDate)   { this.endDate = endDate; }

    public String getLocation()                { return location; }
    public void setLocation(String location)   { this.location = location; }

    public String getStatus()              { return status; }
    public void setStatus(String status)   { this.status = status; }
}
