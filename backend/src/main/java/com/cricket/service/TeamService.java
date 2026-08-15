package com.cricket.service;

import com.cricket.dao.TeamDAO;
import com.cricket.model.Team;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {
    @Autowired private TeamDAO dao;

    public List<Team> getAll()      { return dao.findAll(); }
    public Team getById(int id)     { return dao.findById(id); }
    public boolean create(Team t)   { return dao.save(t) > 0; }
    public boolean update(Team t)   { return dao.update(t) > 0; }
    public boolean delete(int id)   { return dao.delete(id) > 0; }
}
