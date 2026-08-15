package com.cricket.service;

import com.cricket.dao.ScorecardDAO;
import com.cricket.model.Scorecard;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScorecardService {
    @Autowired private ScorecardDAO dao;

    public List<Scorecard> getAll()                     { return dao.findAll(); }
    public Scorecard getById(int id)                    { return dao.findById(id); }
    public List<Scorecard> getByMatch(int matchId)      { return dao.findByMatch(matchId); }
    public boolean create(Scorecard s)                  { return dao.save(s) > 0; }
    public boolean update(Scorecard s)                  { return dao.update(s) > 0; }
    public boolean delete(int id)                       { return dao.delete(id) > 0; }
}
