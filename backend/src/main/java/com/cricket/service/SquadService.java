package com.cricket.service;

import com.cricket.dao.SquadDAO;
import com.cricket.model.Squad;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SquadService {
    @Autowired private SquadDAO dao;

    public List<Squad> getAll()     { return dao.findAll(); }
    public Squad getById(int id)    { return dao.findById(id); }
    public boolean create(Squad s)  { return dao.save(s) > 0; }
    public boolean update(Squad s)  { return dao.update(s) > 0; }
    public boolean delete(int id)   { return dao.delete(id) > 0; }
}
