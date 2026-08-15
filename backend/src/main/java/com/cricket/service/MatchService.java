package com.cricket.service;

import com.cricket.dao.MatchDAO;
import com.cricket.model.Match;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchService {
    @Autowired private MatchDAO dao;

    public List<Match> getAll()                     { return dao.findAll(); }
    public Match getById(int id)                    { return dao.findById(id); }
    public List<Match> getByTournament(int tid)     { return dao.findByTournament(tid); }
    public boolean create(Match m)                  { return dao.save(m) > 0; }
    public boolean update(Match m)                  { return dao.update(m) > 0; }
    public boolean delete(int id)                   { return dao.delete(id) > 0; }
}
