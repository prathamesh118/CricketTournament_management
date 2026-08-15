package com.cricket.service;

import com.cricket.dao.TournamentDAO;
import com.cricket.model.Tournament;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TournamentService {
    @Autowired private TournamentDAO dao;

    public List<Tournament> getAll()        { return dao.findAll(); }
    public Tournament getById(int id)       { return dao.findById(id); }
    public boolean create(Tournament t)     { return dao.save(t) > 0; }
    public boolean update(Tournament t)     { return dao.update(t) > 0; }
    public boolean delete(int id)           { return dao.delete(id) > 0; }
}
